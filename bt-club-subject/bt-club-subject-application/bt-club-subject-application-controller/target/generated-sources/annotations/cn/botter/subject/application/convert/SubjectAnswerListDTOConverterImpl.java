package cn.botter.subject.application.convert;

import cn.botter.subject.application.dto.SubjectAnswerListDTO;
import cn.botter.subject.domain.entity.SubjectAnswerBO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-09T09:38:37+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class SubjectAnswerListDTOConverterImpl implements SubjectAnswerListDTOConverter {

    @Override
    public SubjectAnswerBO convertDtoToBo(SubjectAnswerListDTO subjectAnswerListDTO) {
        if ( subjectAnswerListDTO == null ) {
            return null;
        }

        SubjectAnswerBO subjectAnswerBO = new SubjectAnswerBO();

        subjectAnswerBO.setOptionType( subjectAnswerListDTO.getOptionType() );
        subjectAnswerBO.setOptionContent( subjectAnswerListDTO.getOptionContent() );
        subjectAnswerBO.setIsCorrect( subjectAnswerListDTO.getIsCorrect() );

        return subjectAnswerBO;
    }

    @Override
    public List<SubjectAnswerBO> convertDtoToBoList(List<SubjectAnswerListDTO> subjectAnswerListDTOList) {
        if ( subjectAnswerListDTOList == null ) {
            return null;
        }

        List<SubjectAnswerBO> list = new ArrayList<SubjectAnswerBO>( subjectAnswerListDTOList.size() );
        for ( SubjectAnswerListDTO subjectAnswerListDTO : subjectAnswerListDTOList ) {
            list.add( convertDtoToBo( subjectAnswerListDTO ) );
        }

        return list;
    }
}
