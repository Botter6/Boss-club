package cn.botter.auth.application.convert;

import cn.botter.auth.application.dto.AuthRoleDTO;
import cn.botter.auth.domain.entity.AuthRoleBO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-26T15:36:41+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class AuthRoleConvertImpl implements AuthRoleConvert {

    @Override
    public AuthRoleBO convertDtoToBO(AuthRoleDTO authRoleDTO) {
        if ( authRoleDTO == null ) {
            return null;
        }

        AuthRoleBO authRoleBO = new AuthRoleBO();

        authRoleBO.setId( authRoleDTO.getId() );
        authRoleBO.setRoleName( authRoleDTO.getRoleName() );
        authRoleBO.setRoleKey( authRoleDTO.getRoleKey() );
        authRoleBO.setCreatedBy( authRoleDTO.getCreatedBy() );
        authRoleBO.setCreatedTime( authRoleDTO.getCreatedTime() );
        authRoleBO.setUpdateBy( authRoleDTO.getUpdateBy() );
        authRoleBO.setUpdateTime( authRoleDTO.getUpdateTime() );
        authRoleBO.setIsDeleted( authRoleDTO.getIsDeleted() );

        return authRoleBO;
    }
}
