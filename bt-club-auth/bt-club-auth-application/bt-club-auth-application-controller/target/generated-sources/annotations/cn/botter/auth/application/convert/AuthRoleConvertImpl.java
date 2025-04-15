package cn.botter.auth.application.convert;

import cn.botter.auth.application.dto.AuthRoleDTO;
import cn.botter.auth.domain.entity.AuthRoleBO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-04T16:29:35+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.0.z20250331-1358, environment: Java 21.0.6 (Eclipse Adoptium)"
)
public class AuthRoleConvertImpl implements AuthRoleConvert {

    @Override
    public AuthRoleBO convertDtoToBO(AuthRoleDTO authRoleDTO) {
        if ( authRoleDTO == null ) {
            return null;
        }

        AuthRoleBO authRoleBO = new AuthRoleBO();

        authRoleBO.setCreatedBy( authRoleDTO.getCreatedBy() );
        authRoleBO.setCreatedTime( authRoleDTO.getCreatedTime() );
        authRoleBO.setId( authRoleDTO.getId() );
        authRoleBO.setIsDeleted( authRoleDTO.getIsDeleted() );
        authRoleBO.setRoleKey( authRoleDTO.getRoleKey() );
        authRoleBO.setRoleName( authRoleDTO.getRoleName() );
        authRoleBO.setUpdateBy( authRoleDTO.getUpdateBy() );
        authRoleBO.setUpdateTime( authRoleDTO.getUpdateTime() );

        return authRoleBO;
    }
}
