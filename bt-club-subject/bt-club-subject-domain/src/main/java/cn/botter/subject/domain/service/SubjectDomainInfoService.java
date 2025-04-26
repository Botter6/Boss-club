package cn.botter.subject.domain.service;

import cn.botter.subject.common.entity.PageResult;
import cn.botter.subject.domain.entity.SubjectInfoBO;
import cn.botter.subject.infra.basic.entity.SubjectInfoES;

import java.util.List;

public interface SubjectDomainInfoService {

    void add(SubjectInfoBO subjectInfoBO);

    PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO);

    SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO);

    PageResult<SubjectInfoES> getSubjectPageBySearch(SubjectInfoBO subjectInfoBO);

    List<SubjectInfoBO> getContributeList();
}
