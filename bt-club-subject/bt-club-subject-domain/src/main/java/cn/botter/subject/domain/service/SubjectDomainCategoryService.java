package cn.botter.subject.domain.service;

import cn.botter.subject.domain.entity.SubjectCategoryBO;

import java.util.List;

public interface SubjectDomainCategoryService {
    void add(SubjectCategoryBO subjectCategoryBO);

    /**
     * 查询岗位大类
     * @param
     * @return
     */

    List<SubjectCategoryBO> queryCategory(SubjectCategoryBO subjectCategoryBO);

    /**
     * 更新分类
     * @param subjectCategoryBO
     * @return
     */
    Boolean update(SubjectCategoryBO subjectCategoryBO);

    /**
     * 删除分类
     * @param subjectCategoryBO
     * @return
     */
    Boolean delete(SubjectCategoryBO subjectCategoryBO);

    /**
     * 一次性查询所有的Category和Label
     * @param subjectCategoryBO
     * @return
     */
    List<SubjectCategoryBO> queryCategoryAndLabel(SubjectCategoryBO subjectCategoryBO);
}
