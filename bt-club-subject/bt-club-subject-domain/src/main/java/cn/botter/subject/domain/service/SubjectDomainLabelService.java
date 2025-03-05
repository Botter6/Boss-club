package cn.botter.subject.domain.service;

import cn.botter.subject.domain.entity.SubjectLabelBO;

import java.util.List;

public interface SubjectDomainLabelService {
    Boolean add(SubjectLabelBO subjectLabelBO);

    Boolean update(SubjectLabelBO subjectLabelBO);

    Boolean delete(SubjectLabelBO subjectLabelBO);

    List<SubjectLabelBO> queryLabelByCategoryId(SubjectLabelBO subjectLabelBO);
}
