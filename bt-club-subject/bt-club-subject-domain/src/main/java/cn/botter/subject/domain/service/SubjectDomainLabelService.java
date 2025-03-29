package cn.botter.subject.domain.service;

import cn.botter.subject.domain.entity.SubjectLabelBO;

import java.util.List;

public interface SubjectDomainLabelService {
    /**
     * 新建label标签
     * @param subjectLabelBO
     * @return
     */
    Boolean add(SubjectLabelBO subjectLabelBO);

    /**
     * 更新label标签
     * @param subjectLabelBO
     * @return
     */
    Boolean update(SubjectLabelBO subjectLabelBO);

    /**
     * 删除label标签
     * @param subjectLabelBO
     * @return
     */
    Boolean delete(SubjectLabelBO subjectLabelBO);

    /**
     * 根据CategoryId查询Label
     * @param subjectLabelBO
     * @return
     */
    List<SubjectLabelBO> queryLabelByCategoryId(SubjectLabelBO subjectLabelBO);
}
