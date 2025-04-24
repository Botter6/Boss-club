package cn.botter.auth.application.convert;

import cn.botter.auth.domain.entity.AuthUserBO;
import cn.botter.auth.entity.AuthUserDTO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-20T12:18:51+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class AuthUserConvertImpl implements AuthUserConvert {

    @Override
    public AuthUserBO convertDtoToBO(AuthUserDTO authUserDTO) {
        if ( authUserDTO == null ) {
            return null;
        }

        AuthUserBO authUserBO = new AuthUserBO();

        authUserBO.setId( authUserDTO.getId() );
        authUserBO.setUserName( authUserDTO.getUserName() );
        authUserBO.setNickName( authUserDTO.getNickName() );
        authUserBO.setEmail( authUserDTO.getEmail() );
        authUserBO.setPhone( authUserDTO.getPhone() );
        authUserBO.setPassword( authUserDTO.getPassword() );
        authUserBO.setSex( authUserDTO.getSex() );
        authUserBO.setAvatar( authUserDTO.getAvatar() );
        authUserBO.setStatus( authUserDTO.getStatus() );
        authUserBO.setIntroduce( authUserDTO.getIntroduce() );
        authUserBO.setExtJson( authUserDTO.getExtJson() );
        authUserBO.setCreatedBy( authUserDTO.getCreatedBy() );
        authUserBO.setCreatedTime( authUserDTO.getCreatedTime() );
        authUserBO.setUpdateBy( authUserDTO.getUpdateBy() );
        authUserBO.setUpdateTime( authUserDTO.getUpdateTime() );
        authUserBO.setIsDeleted( authUserDTO.getIsDeleted() );

        return authUserBO;
    }

    @Override
    public AuthUserDTO convertBoToDto(AuthUserBO getUserBO) {
        if ( getUserBO == null ) {
            return null;
        }

        AuthUserDTO authUserDTO = new AuthUserDTO();

        authUserDTO.setId( getUserBO.getId() );
        authUserDTO.setUserName( getUserBO.getUserName() );
        authUserDTO.setNickName( getUserBO.getNickName() );
        authUserDTO.setEmail( getUserBO.getEmail() );
        authUserDTO.setPhone( getUserBO.getPhone() );
        authUserDTO.setPassword( getUserBO.getPassword() );
        authUserDTO.setSex( getUserBO.getSex() );
        authUserDTO.setAvatar( getUserBO.getAvatar() );
        authUserDTO.setStatus( getUserBO.getStatus() );
        authUserDTO.setIntroduce( getUserBO.getIntroduce() );
        authUserDTO.setExtJson( getUserBO.getExtJson() );
        authUserDTO.setCreatedBy( getUserBO.getCreatedBy() );
        authUserDTO.setCreatedTime( getUserBO.getCreatedTime() );
        authUserDTO.setUpdateBy( getUserBO.getUpdateBy() );
        authUserDTO.setUpdateTime( getUserBO.getUpdateTime() );
        authUserDTO.setIsDeleted( getUserBO.getIsDeleted() );

        return authUserDTO;
    }
}
