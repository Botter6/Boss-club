package cn.botter.auth.application.convert;

import cn.botter.auth.domain.entity.AuthUserBO;
import cn.botter.auth.entity.AuthUserDTO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-04T16:29:35+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.0.z20250331-1358, environment: Java 21.0.6 (Eclipse Adoptium)"
)
public class AuthUserConvertImpl implements AuthUserConvert {

    @Override
    public AuthUserBO convertDtoToBO(AuthUserDTO authUserDTO) {
        if ( authUserDTO == null ) {
            return null;
        }

        AuthUserBO authUserBO = new AuthUserBO();

        authUserBO.setAvatar( authUserDTO.getAvatar() );
        authUserBO.setCreatedBy( authUserDTO.getCreatedBy() );
        authUserBO.setCreatedTime( authUserDTO.getCreatedTime() );
        authUserBO.setEmail( authUserDTO.getEmail() );
        authUserBO.setExtJson( authUserDTO.getExtJson() );
        authUserBO.setId( authUserDTO.getId() );
        authUserBO.setIntroduce( authUserDTO.getIntroduce() );
        authUserBO.setIsDeleted( authUserDTO.getIsDeleted() );
        authUserBO.setNickName( authUserDTO.getNickName() );
        authUserBO.setPassword( authUserDTO.getPassword() );
        authUserBO.setPhone( authUserDTO.getPhone() );
        authUserBO.setSex( authUserDTO.getSex() );
        authUserBO.setStatus( authUserDTO.getStatus() );
        authUserBO.setUpdateBy( authUserDTO.getUpdateBy() );
        authUserBO.setUpdateTime( authUserDTO.getUpdateTime() );
        authUserBO.setUserName( authUserDTO.getUserName() );

        return authUserBO;
    }

    @Override
    public AuthUserDTO convertBoToDto(AuthUserBO getUserBO) {
        if ( getUserBO == null ) {
            return null;
        }

        AuthUserDTO authUserDTO = new AuthUserDTO();

        authUserDTO.setAvatar( getUserBO.getAvatar() );
        authUserDTO.setCreatedBy( getUserBO.getCreatedBy() );
        authUserDTO.setCreatedTime( getUserBO.getCreatedTime() );
        authUserDTO.setEmail( getUserBO.getEmail() );
        authUserDTO.setExtJson( getUserBO.getExtJson() );
        authUserDTO.setId( getUserBO.getId() );
        authUserDTO.setIntroduce( getUserBO.getIntroduce() );
        authUserDTO.setIsDeleted( getUserBO.getIsDeleted() );
        authUserDTO.setNickName( getUserBO.getNickName() );
        authUserDTO.setPassword( getUserBO.getPassword() );
        authUserDTO.setPhone( getUserBO.getPhone() );
        authUserDTO.setSex( getUserBO.getSex() );
        authUserDTO.setStatus( getUserBO.getStatus() );
        authUserDTO.setUpdateBy( getUserBO.getUpdateBy() );
        authUserDTO.setUpdateTime( getUserBO.getUpdateTime() );
        authUserDTO.setUserName( getUserBO.getUserName() );

        return authUserDTO;
    }
}
