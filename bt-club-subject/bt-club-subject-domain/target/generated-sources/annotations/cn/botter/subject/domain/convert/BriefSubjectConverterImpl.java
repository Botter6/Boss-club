package cn.botter.subject.domain.convert;

import cn.botter.subject.domain.entity.SubjectAnswerBO;
import cn.botter.subject.infra.basic.entity.SubjectBrief;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-20T12:47:43+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class BriefSubjectConverterImpl implements BriefSubjectConverter {

    @Override
    public SubjectBrief convertBoToBrief(SubjectAnswerBO answerListBO) {
        if ( answerListBO == null ) {
            return null;
        }

        SubjectBrief subjectBrief = new SubjectBrief();

        return subjectBrief;
    }
}
