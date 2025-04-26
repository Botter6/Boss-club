package cn.botter.subject.application.convert;

import cn.botter.subject.application.dto.SubjectAnswerListDTO;
import cn.botter.subject.application.dto.SubjectInfoDTO;
import cn.botter.subject.domain.entity.SubjectAnswerBO;
import cn.botter.subject.domain.entity.SubjectInfoBO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-26T17:44:25+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class SubjectInfoDTOConverterImpl implements SubjectInfoDTOConverter {

    @Override
    public SubjectInfoBO convertDtoToBo(SubjectInfoDTO subjectInfoDTO) {
        if ( subjectInfoDTO == null ) {
            return null;
        }

        SubjectInfoBO subjectInfoBO = new SubjectInfoBO();

        subjectInfoBO.setPageNo( subjectInfoDTO.getPageNo() );
        subjectInfoBO.setPageSize( subjectInfoDTO.getPageSize() );
        subjectInfoBO.setId( subjectInfoDTO.getId() );
        subjectInfoBO.setSubjectName( subjectInfoDTO.getSubjectName() );
        subjectInfoBO.setSubjectDifficult( subjectInfoDTO.getSubjectDifficult() );
        subjectInfoBO.setSettleName( subjectInfoDTO.getSettleName() );
        subjectInfoBO.setSubjectType( subjectInfoDTO.getSubjectType() );
        subjectInfoBO.setSubjectScore( subjectInfoDTO.getSubjectScore() );
        subjectInfoBO.setSubjectParse( subjectInfoDTO.getSubjectParse() );
        subjectInfoBO.setSubjectAnswer( subjectInfoDTO.getSubjectAnswer() );
        List<Integer> list = subjectInfoDTO.getCategoryIds();
        if ( list != null ) {
            subjectInfoBO.setCategoryIds( new ArrayList<Integer>( list ) );
        }
        List<Integer> list1 = subjectInfoDTO.getLabelIds();
        if ( list1 != null ) {
            subjectInfoBO.setLabelIds( new ArrayList<Integer>( list1 ) );
        }
        subjectInfoBO.setOptionList( subjectAnswerListDTOListToSubjectAnswerBOList( subjectInfoDTO.getOptionList() ) );
        subjectInfoBO.setIsDeleted( subjectInfoDTO.getIsDeleted() );
        subjectInfoBO.setLabelId( subjectInfoDTO.getLabelId() );
        subjectInfoBO.setCategoryId( subjectInfoDTO.getCategoryId() );
        List<String> list3 = subjectInfoDTO.getLabelName();
        if ( list3 != null ) {
            subjectInfoBO.setLabelName( new ArrayList<String>( list3 ) );
        }
        subjectInfoBO.setKeyWord( subjectInfoDTO.getKeyWord() );
        subjectInfoBO.setCreateUser( subjectInfoDTO.getCreateUser() );
        subjectInfoBO.setCreateUserAvatar( subjectInfoDTO.getCreateUserAvatar() );
        subjectInfoBO.setSubjectCount( subjectInfoDTO.getSubjectCount() );
        subjectInfoBO.setLiked( subjectInfoDTO.getLiked() );
        subjectInfoBO.setLikedCount( subjectInfoDTO.getLikedCount() );
        subjectInfoBO.setNextSubjectId( subjectInfoDTO.getNextSubjectId() );
        subjectInfoBO.setLastSubjectId( subjectInfoDTO.getLastSubjectId() );

        return subjectInfoBO;
    }

    @Override
    public SubjectInfoDTO convertBoToDto(SubjectInfoBO resultInfoBO) {
        if ( resultInfoBO == null ) {
            return null;
        }

        SubjectInfoDTO subjectInfoDTO = new SubjectInfoDTO();

        subjectInfoDTO.setPageNo( resultInfoBO.getPageNo() );
        subjectInfoDTO.setPageSize( resultInfoBO.getPageSize() );
        subjectInfoDTO.setId( resultInfoBO.getId() );
        subjectInfoDTO.setSubjectName( resultInfoBO.getSubjectName() );
        subjectInfoDTO.setSubjectDifficult( resultInfoBO.getSubjectDifficult() );
        subjectInfoDTO.setSettleName( resultInfoBO.getSettleName() );
        subjectInfoDTO.setSubjectType( resultInfoBO.getSubjectType() );
        subjectInfoDTO.setSubjectScore( resultInfoBO.getSubjectScore() );
        subjectInfoDTO.setSubjectParse( resultInfoBO.getSubjectParse() );
        subjectInfoDTO.setSubjectAnswer( resultInfoBO.getSubjectAnswer() );
        List<Integer> list = resultInfoBO.getCategoryIds();
        if ( list != null ) {
            subjectInfoDTO.setCategoryIds( new ArrayList<Integer>( list ) );
        }
        List<Integer> list1 = resultInfoBO.getLabelIds();
        if ( list1 != null ) {
            subjectInfoDTO.setLabelIds( new ArrayList<Integer>( list1 ) );
        }
        subjectInfoDTO.setOptionList( subjectAnswerBOListToSubjectAnswerListDTOList( resultInfoBO.getOptionList() ) );
        subjectInfoDTO.setIsDeleted( resultInfoBO.getIsDeleted() );
        subjectInfoDTO.setLabelId( resultInfoBO.getLabelId() );
        subjectInfoDTO.setCategoryId( resultInfoBO.getCategoryId() );
        List<String> list3 = resultInfoBO.getLabelName();
        if ( list3 != null ) {
            subjectInfoDTO.setLabelName( new ArrayList<String>( list3 ) );
        }
        subjectInfoDTO.setKeyWord( resultInfoBO.getKeyWord() );
        subjectInfoDTO.setCreateUser( resultInfoBO.getCreateUser() );
        subjectInfoDTO.setCreateUserAvatar( resultInfoBO.getCreateUserAvatar() );
        subjectInfoDTO.setSubjectCount( resultInfoBO.getSubjectCount() );
        subjectInfoDTO.setLiked( resultInfoBO.getLiked() );
        subjectInfoDTO.setLikedCount( resultInfoBO.getLikedCount() );
        subjectInfoDTO.setNextSubjectId( resultInfoBO.getNextSubjectId() );
        subjectInfoDTO.setLastSubjectId( resultInfoBO.getLastSubjectId() );

        return subjectInfoDTO;
    }

    @Override
    public List<SubjectInfoDTO> convertBoToDtoList(List<SubjectInfoBO> boList) {
        if ( boList == null ) {
            return null;
        }

        List<SubjectInfoDTO> list = new ArrayList<SubjectInfoDTO>( boList.size() );
        for ( SubjectInfoBO subjectInfoBO : boList ) {
            list.add( convertBoToDto( subjectInfoBO ) );
        }

        return list;
    }

    protected SubjectAnswerBO subjectAnswerListDTOToSubjectAnswerBO(SubjectAnswerListDTO subjectAnswerListDTO) {
        if ( subjectAnswerListDTO == null ) {
            return null;
        }

        SubjectAnswerBO subjectAnswerBO = new SubjectAnswerBO();

        subjectAnswerBO.setOptionType( subjectAnswerListDTO.getOptionType() );
        subjectAnswerBO.setOptionContent( subjectAnswerListDTO.getOptionContent() );
        subjectAnswerBO.setIsCorrect( subjectAnswerListDTO.getIsCorrect() );

        return subjectAnswerBO;
    }

    protected List<SubjectAnswerBO> subjectAnswerListDTOListToSubjectAnswerBOList(List<SubjectAnswerListDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<SubjectAnswerBO> list1 = new ArrayList<SubjectAnswerBO>( list.size() );
        for ( SubjectAnswerListDTO subjectAnswerListDTO : list ) {
            list1.add( subjectAnswerListDTOToSubjectAnswerBO( subjectAnswerListDTO ) );
        }

        return list1;
    }

    protected SubjectAnswerListDTO subjectAnswerBOToSubjectAnswerListDTO(SubjectAnswerBO subjectAnswerBO) {
        if ( subjectAnswerBO == null ) {
            return null;
        }

        SubjectAnswerListDTO subjectAnswerListDTO = new SubjectAnswerListDTO();

        subjectAnswerListDTO.setOptionType( subjectAnswerBO.getOptionType() );
        subjectAnswerListDTO.setOptionContent( subjectAnswerBO.getOptionContent() );
        subjectAnswerListDTO.setIsCorrect( subjectAnswerBO.getIsCorrect() );

        return subjectAnswerListDTO;
    }

    protected List<SubjectAnswerListDTO> subjectAnswerBOListToSubjectAnswerListDTOList(List<SubjectAnswerBO> list) {
        if ( list == null ) {
            return null;
        }

        List<SubjectAnswerListDTO> list1 = new ArrayList<SubjectAnswerListDTO>( list.size() );
        for ( SubjectAnswerBO subjectAnswerBO : list ) {
            list1.add( subjectAnswerBOToSubjectAnswerListDTO( subjectAnswerBO ) );
        }

        return list1;
    }
}
