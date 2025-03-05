package cn.botter.subject.domain.service.impl;

import cn.botter.subject.common.enums.IsDeletedEnum;
import cn.botter.subject.domain.convert.SubjectCategoryConverter;
import cn.botter.subject.domain.entity.SubjectCategoryBO;
import cn.botter.subject.domain.service.SubjectDomainCategoryService;
import cn.botter.subject.infra.basic.entity.SubjectCategory;
import cn.botter.subject.infra.basic.service.SubjectCategoryService;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
@Slf4j
public class SubjectDomainCategoryServiceImpl implements SubjectDomainCategoryService {

    @Resource
    private SubjectCategoryService subjectCategoryService;

    @Override
    public void add(SubjectCategoryBO subjectCategoryBO) {
        if (log.isInfoEnabled()){
            log.info("SubjectCategoryController.add.bo:{}", JSON.toJSONString(subjectCategoryBO));

        }
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        System.out.println(subjectCategory);
        subjectCategory.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
        SubjectCategory category = subjectCategoryService.insert(subjectCategory);
    }

    @Override
    public List<SubjectCategoryBO> queryCategory(SubjectCategoryBO subjectCategoryBO) {
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        subjectCategory.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
        List<SubjectCategory> subjectCategoryList = subjectCategoryService.queryCategory(subjectCategory);
        List<SubjectCategoryBO> bolist = SubjectCategoryConverter.INSTANCE
                .convertBoToCategoryList(subjectCategoryList);
        if (log.isInfoEnabled()){
            log.info("SubjectCategoryController.queryPrimaryCategory.bolist:{}", JSON.toJSONString(bolist));
        }
        return bolist;
    }

    @Override
    public Boolean update(SubjectCategoryBO subjectCategoryBO) {
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        int count = subjectCategoryService.update(subjectCategory);
        if (log.isInfoEnabled()){
            log.info("SubjectCategoryController.update.boolean:{}", JSON.toJSONString(count));
        }
        return count>0;
    }

    @Override
    public Boolean delete(SubjectCategoryBO subjectCategoryBO) {
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        subjectCategory.setIsDeleted(IsDeletedEnum.DELETED.getCode());        int count = subjectCategoryService.update(subjectCategory);

        if (log.isInfoEnabled()){
            log.info("SubjectCategoryController.delete.boolean:{}", JSON.toJSONString(count));
        }
        return count > 0;
    }

}
