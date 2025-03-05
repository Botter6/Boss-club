package cn.botter.subject.application.convert;


import cn.botter.subject.application.dto.SubjectLabelDTO;
import cn.botter.subject.domain.entity.SubjectLabelBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectLabelDTOConverter {

    SubjectLabelDTOConverter INSTANCE = Mappers.getMapper(SubjectLabelDTOConverter.class);

    /**
     * 标签DTO
     * @param subjectLabelDTO
     * @return
     */
    SubjectLabelBO convertDtoToBo(SubjectLabelDTO subjectLabelDTO);

    List<SubjectLabelDTO> convertBoToDTOList(List<SubjectLabelBO> subjectLabelBOS);

    SubjectLabelBO convertDtoToCategoryBO(SubjectLabelDTO subjectLabelDTO);


}
