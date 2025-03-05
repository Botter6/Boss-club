package cn.botter.subject.domain.service;

import cn.botter.subject.common.entity.PageResult;
import cn.botter.subject.domain.entity.SubjectInfoBO;

public interface SubjectDomainInfoService {

    void add(SubjectInfoBO subjectInfoBO);

    PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO);

    SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO);
}
