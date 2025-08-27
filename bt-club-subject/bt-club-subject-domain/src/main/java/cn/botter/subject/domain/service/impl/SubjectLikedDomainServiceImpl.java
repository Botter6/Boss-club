package cn.botter.subject.domain.service.impl;

import cn.botter.subject.common.entity.PageResult;
import cn.botter.subject.common.enums.IsDeletedEnum;
import cn.botter.subject.common.enums.LikedEnum;
import cn.botter.subject.common.utils.LoginUtil;
import cn.botter.subject.domain.convert.SubjectLikedBOConverter;
import cn.botter.subject.domain.entity.SubjectLikedBO;
import cn.botter.subject.domain.redis.RedisUtil;
import cn.botter.subject.domain.service.SubjectLikedDomainService;
import cn.botter.subject.infra.basic.entity.SubjectInfo;
import cn.botter.subject.infra.basic.entity.SubjectLiked;
import cn.botter.subject.infra.basic.service.SubjectInfoService;
import cn.botter.subject.infra.basic.service.SubjectLikedService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * 题目点赞表 领域service实现了
 *
 * @author botter
 * @since 2025-05-04 15:01:32
 */
@Service
@Slf4j
public class SubjectLikedDomainServiceImpl implements SubjectLikedDomainService {

    @Resource
    private SubjectLikedService subjectLikedService;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private SubjectInfoService subjectInfoService;
//    private LoginUtil loginUtil;

    private static final String SUBJECT_LIKED_KEY = "subject.liked";

    private static final String SUBJECT_LIKED_COUNT_KEY = "subject.liked.count";

    private static final String SUBJECT_LIKED_DETAIL_KEY = "subject.liked.detail";

    @Override
    public void add(SubjectLikedBO subjectLikedBO) {
        //基于redis的内存操作,这里没有和db进行交互

        Long subjectId = subjectLikedBO.getSubjectId();
        Integer status = subjectLikedBO.getStatus();
        String likeUserId = subjectLikedBO.getLikeUserId();

        String hashKey = String.valueOf(subjectId) + ":" + likeUserId;
        redisUtil.putHash(SUBJECT_LIKED_KEY, hashKey, status);
        String countKey =SUBJECT_LIKED_COUNT_KEY+"."+subjectId;
        String detailKey = SUBJECT_LIKED_DETAIL_KEY+"."+subjectId+"."+likeUserId;

        if (LikedEnum.LIKED.getCode() == status){
            redisUtil.increment(countKey , 1);
            redisUtil.set(detailKey,"1");
        }else {
            Integer count = redisUtil.getInt(countKey);
            if (Objects.isNull(count) || count <= 0){
                return;
            }
            redisUtil.increment(countKey , -1);
            redisUtil.del(detailKey);
        }

    }
    @Override
    public Boolean isLiked(String subjectId, String userId) {
        String detailKey = SUBJECT_LIKED_DETAIL_KEY+"."+subjectId+"."+userId;
        return redisUtil.get(detailKey) != null;
    }

    @Override
    public Integer getLikedCount(String subjectId) {
        String countKey =SUBJECT_LIKED_COUNT_KEY+"."+subjectId;
//        int count = redisUtil.getInt(countKey);
//        if (Objects.isNull(count) || count <= 0) {
//            return 0;
//        }
//        return count;
        Integer count = redisUtil.getInt(countKey);
        if (Objects.isNull(count) || count <= 0) {
            return 0;
        }
        return count;
    }

    @Override
    public void syncLiked() {
        Map<Object, Object> subjectLikedMap = redisUtil.getHashAndDelete(SUBJECT_LIKED_KEY);
        log.info("subjectLikedMap:{}", subjectLikedMap);
        if (MapUtils.isEmpty(subjectLikedMap)) {
            return ;
        }
        List<SubjectLiked> subjectLikedList = new ArrayList<>();
        subjectLikedMap.forEach((key, value) -> {
            SubjectLiked subjectLiked = new SubjectLiked();
            String[] splitKeys = key.toString().split(":");
            String subjectId = splitKeys[0];
            String likeUserId = splitKeys[1];
            subjectLiked.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
            subjectLiked.setCreatedTime(new Date());
            subjectLiked.setSubjectId(Long.valueOf(subjectId));
            subjectLiked.setLikeUserId(likeUserId);
            subjectLiked.setStatus((Integer) value);
            subjectLikedList.add(subjectLiked);
        });
        subjectLikedService.batchInsertOrUpdate(subjectLikedList);
    }

    @Override
    public PageResult<SubjectLikedBO> getSubjectLikedPage(SubjectLikedBO subjectLikedBO) {
        PageResult<SubjectLikedBO> pageResult = new PageResult<>();
        pageResult.setPageNo(subjectLikedBO.getPageNo());
        pageResult.setPageSize(subjectLikedBO.getPageSize());
        int start = (subjectLikedBO.getPageNo() - 1) * subjectLikedBO.getPageSize();
        SubjectLiked subjectLiked = SubjectLikedBOConverter.INSTANCE.convertBOToEntity(subjectLikedBO);
        subjectLiked.setLikeUserId(LoginUtil.getLoginId());
        int count = subjectLikedService.countByCondition(subjectLiked);
        if(count <= 0){
            return pageResult;
        }
        subjectLiked.setStatus(1);
        subjectLiked.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
        List<SubjectLiked> subjectLikedList = subjectLikedService.queryByPage(subjectLiked , start , subjectLikedBO.getPageSize());
        List<SubjectLikedBO> converted = SubjectLikedBOConverter.INSTANCE.convertListInfoToBO(subjectLikedList);
        converted.forEach(info ->{
            SubjectInfo subjectInfo = subjectInfoService.queryById(info.getSubjectId().intValue());
            info.setSubjectName(subjectInfo.getSubjectName());
        });
        pageResult.setResult(converted);
        pageResult.setTotal(count);
        return pageResult;
    }

    @Override
    public Boolean update(SubjectLikedBO subjectLikedBO) {
        SubjectLiked subjectLiked = SubjectLikedBOConverter.INSTANCE.convertBOToEntity(subjectLikedBO);
        return subjectLikedService.update(subjectLiked) > 0;
    }

    @Override
    public Boolean delete(SubjectLikedBO subjectLikedBO) {
        SubjectLiked subjectLiked = new SubjectLiked();
        subjectLiked.setId(subjectLikedBO.getId());
        subjectLiked.setIsDeleted(IsDeletedEnum.DELETED.getCode());
        return subjectLikedService.update(subjectLiked) > 0;
    }


}
