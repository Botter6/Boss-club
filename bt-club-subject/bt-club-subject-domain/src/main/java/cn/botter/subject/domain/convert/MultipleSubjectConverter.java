package cn.botter.subject.domain.convert;

import cn.botter.subject.domain.entity.SubjectAnswerBO;
import cn.botter.subject.domain.entity.SubjectLabelBO;
import cn.botter.subject.infra.basic.entity.SubjectLabel;
import cn.botter.subject.infra.basic.entity.SubjectMultiple;
import cn.botter.subject.infra.basic.entity.SubjectRadio;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MultipleSubjectConverter {

    MultipleSubjectConverter INSTANCE = Mappers.getMapper(MultipleSubjectConverter.class);

    /**
     *
     * @param answerListBO
     * @return
     */
    SubjectMultiple convertBoToRadio(SubjectAnswerBO answerListBO);

    List<SubjectAnswerBO> convertRadioToAnswerBO(List<SubjectMultiple> result);
}
