package cn.botter.subject.domain.service.impl;

import cn.botter.subject.common.entity.PageResult;
import cn.botter.subject.common.enums.IsDeletedEnum;
import cn.botter.subject.common.utils.IdWorkerUtil;
import cn.botter.subject.common.utils.LoginUtil;
import cn.botter.subject.domain.convert.SubjectInfoConverter;
import cn.botter.subject.domain.entity.SubjectInfoBO;
import cn.botter.subject.domain.handler.subject.SubjectTypeHandler;
import cn.botter.subject.domain.handler.subject.SubjectTypeHandlerFactory;
import cn.botter.subject.domain.redis.RedisUtil;
import cn.botter.subject.domain.service.SubjectDomainInfoService;
import cn.botter.subject.domain.service.SubjectLikedDomainService;
import cn.botter.subject.infra.basic.entity.SubjectInfo;
import cn.botter.subject.infra.basic.entity.SubjectInfoES;
import cn.botter.subject.infra.basic.entity.SubjectLabel;
import cn.botter.subject.infra.basic.entity.SubjectMapping;
import cn.botter.subject.infra.basic.service.*;
import cn.botter.subject.infra.entity.UserInfo;
import cn.botter.subject.infra.rpc.UserRpc;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SubjectDomainInfoServiceImpl implements SubjectDomainInfoService {

    @Resource
    private SubjectInfoService subjectInfoService;
    @Resource
    private SubjectTypeHandlerFactory subjectTypeHandlerFactory;
    @Resource
    private SubjectMappingService subjectMappingService;
    @Resource
    private SubjectBriefService subjectBriefService;
    @Resource
    private SubjectLabelService subjectLabelService;
    @Resource
    private SubjectESService subjectESService;
    @Resource
    private SubjectLikedDomainService subjectLikedDomainService;
    @Resource
    private UserRpc userRpc;
    @Resource
    private RedisUtil redisUtil;
    private static final String RANK_KEY = "subject_rank";

    public void add(SubjectInfoBO subjectInfoBO) {
        if (log.isInfoEnabled()) {
            log.info("SubjectDomainInfoServiceImpl.add.bo:{}", JSON.toJSONString(subjectInfoBO));
        }
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBO);
//        设置默认为未删除
        subjectInfo.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
        SubjectInfo insertedSubjectInfo = subjectInfoService.insert(subjectInfo);
        subjectInfoBO.setId(insertedSubjectInfo.getId());
        String createByUser = insertedSubjectInfo.getCreatedBy();
        int subjectType = subjectInfo.getSubjectType();

        //根据SubjectType识别Handler类型
        List<SubjectMapping> subjectMappingList = new LinkedList<>();
            /*
                这里的业务为：将subject_mapping表将info表、category表和label表进行逻辑关联
             */
        /**
         数据为：
         SubjectInfoDTO(id=null, subjectName=1, subjectDifficult=1, settleName=null, subjectType=4, subjectScore=1,
         subjectParse=解析什么, subjectAnswer=<p>1</p>, categoryIds=[14], labelIds=[], optionList=null, isDeleted=null, labelId=null,
         categoryId=null, labelName=null, KeyWord=null, createUser=null, createUserAvatar=null, subjectCount=null, liked=null, likedCount=null, nextSubjectId=null, lastSubjectId=null)
         */
        subjectInfoBO.getCategoryIds().forEach(categoryId -> {
            subjectInfoBO.getLabelIds().forEach(labelId -> {
                SubjectMapping subjectMapping = new SubjectMapping();
                subjectMapping.setSubjectId(subjectInfoBO.getId());
                subjectMapping.setCategoryId(categoryId);
                subjectMapping.setLabelId(labelId);
                subjectMapping.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
                subjectMappingList.add(subjectMapping);
            });
        });
        subjectMappingService.insertBatch(subjectMappingList);

            /*
                实现工厂加策略模式，新建SubjectTypeHandler接口，然后让4种题目类型实现这种接口 让后续的扩展就只需实现接口即可

             */
        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectType);
        handler.add(subjectInfoBO);
        //同步到es中
        SubjectInfoES subjectInfoEs = new SubjectInfoES();
        subjectInfoEs.setDocId(new IdWorkerUtil(1, 1, 1).nextId());
        subjectInfoEs.setSubjectId(subjectInfo.getId());
        subjectInfoEs.setSubjectAnswer(subjectInfoBO.getSubjectAnswer());
        subjectInfoEs.setCreateTime(new Date().getTime());
        subjectInfoEs.setCreateUser(createByUser);
        subjectInfoEs.setSubjectName(subjectInfo.getSubjectName());
        subjectInfoEs.setSubjectType(subjectType);
        subjectESService.insert(subjectInfoEs);

//        将出题信息存入redis中
        redisUtil.addScore(RANK_KEY, LoginUtil.getLoginId(), 1);
    }

    @Override
    public PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO) {
        PageResult<SubjectInfoBO> result = new PageResult<>();
        result.setPageNo(subjectInfoBO.getPageNo());
        result.setPageSize(subjectInfoBO.getPageSize());
        Integer start = (subjectInfoBO.getPageNo() - 1) * subjectInfoBO.getPageSize();
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBO);
        int count = subjectInfoService.countByCondition(subjectInfo, subjectInfoBO.getCategoryId(), subjectInfoBO.getLabelId());

        if (count == 0) {
            return result;
        }

        List<SubjectInfo> subjectInfoList = subjectInfoService.queryPage(subjectInfo, subjectInfoBO.getCategoryId(),
                subjectInfoBO.getLabelId(), start, subjectInfoBO.getPageSize());

        List<SubjectInfoBO> res = SubjectInfoConverter.INSTANCE.convertListInfoToBO(subjectInfoList);
        res.forEach(info -> {
            SubjectMapping subjectMapping = new SubjectMapping();
            subjectMapping.setSubjectId(info.getId());
            List<SubjectMapping> subjectMappingList = subjectMappingService.queryLabelId(subjectMapping);
            List<Integer> LableIdList = subjectMappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
            List<SubjectLabel> subjectLabelList = subjectLabelService.batchQueryById(LableIdList);
            List<String> labelNameList = subjectLabelList.stream().map(SubjectLabel::getLabelName).collect(Collectors.toList());
            info.setLabelName(labelNameList);
        });
        result.setResult(res);
        result.setTotal(count);
        return result;
    }

    @Override
    public SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO) {
        if (log.isInfoEnabled()) {
            log.info("querySubjectInfo:{}", JSON.toJSONString(subjectInfoBO));
        }
        SubjectInfo subjectInfo = subjectInfoService.queryById(subjectInfoBO.getId());
        SubjectInfoBO subjectInfoBO1 = SubjectInfoConverter.INSTANCE.convertInfoToBO(subjectInfo);
        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectInfo.getSubjectType());
        SubjectInfoBO query = handler.query(subjectInfo.getId());
        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setSubjectId(subjectInfoBO.getId());
        subjectMapping.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
        List<SubjectMapping> subjectMappings = subjectMappingService.queryLabelId(subjectMapping);
        List<Integer> collect = subjectMappings.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        List<SubjectLabel> labelList = subjectLabelService.batchQueryById(collect);
        List<String> labelName = labelList.stream().map(SubjectLabel::getLabelName).collect(Collectors.toList());
        subjectInfoBO1.setOptionList(query.getOptionList());
        subjectInfoBO1.setSubjectAnswer(query.getSubjectAnswer());
        subjectInfoBO1.setLabelName(labelName);
        subjectInfoBO1.setLiked(subjectLikedDomainService.isLiked(subjectInfoBO.getId().toString() ,
                LoginUtil.getLoginId()));
        subjectInfoBO1.setLikedCount(subjectLikedDomainService.getLikedCount(subjectInfoBO.getId().toString()));
        return subjectInfoBO1;
    }

    @Override
    public PageResult<SubjectInfoES> getSubjectPageBySearch(SubjectInfoBO subjectInfoBO) {
        SubjectInfoES subjectInfoES = new SubjectInfoES();
        subjectInfoES.setKeyWord(subjectInfoBO.getKeyWord());
        subjectInfoES.setPageNo(subjectInfoBO.getPageNo());
        subjectInfoES.setPageSize(subjectInfoBO.getPageSize());
        return subjectESService.querySubjectList(subjectInfoES);
    }

    @Override
    public List<SubjectInfoBO> getContributeList() {
        Set<ZSetOperations.TypedTuple<String>> typedTuples = redisUtil.reverseRangeWithScores(RANK_KEY, 0, 5);
        if (log.isInfoEnabled()) {
            log.info("getContributeList.typedTuples:{}", JSON.toJSONString(typedTuples));
        }
        if (CollectionUtils.isEmpty(typedTuples)) {
            return Collections.emptyList();
        }
        List<SubjectInfoBO> boList = new LinkedList<>();
        typedTuples.forEach((rank -> {
            SubjectInfoBO subjectInfoBO = new SubjectInfoBO();
            subjectInfoBO.setSubjectCount(rank.getScore().intValue());
            UserInfo userInfo = userRpc.getUserInfo(rank.getValue());
            subjectInfoBO.setCreateUser(userInfo.getNickName());
            subjectInfoBO.setCreateUserAvatar(userInfo.getAvatar());
            boList.add(subjectInfoBO);
        }));
        return boList;
    }

}
