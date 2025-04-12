package cn.botter.auth.domain.convert;

import cn.botter.auth.domain.entity.AuthRoleBO;
import cn.botter.auth.infra.basic.entity.AuthRole;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-04T16:29:34+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.0.z20250331-1358, environment: Java 21.0.6 (Eclipse Adoptium)"
)
public class AuthRoleConvertImpl implements AuthRoleConvert {

    @Override
    public AuthRole convertBoToRole(AuthRoleBO authRoleBO) {
        if ( authRoleBO == null ) {
            return null;
        }

        AuthRole authRole = new AuthRole();

        authRole.setCreatedBy( authRoleBO.getCreatedBy() );
        authRole.setCreatedTime( authRoleBO.getCreatedTime() );
        authRole.setId( authRoleBO.getId() );
        authRole.setIsDeleted( authRoleBO.getIsDeleted() );
        authRole.setRoleKey( authRoleBO.getRoleKey() );
        authRole.setRoleName( authRoleBO.getRoleName() );
        authRole.setUpdateBy( authRoleBO.getUpdateBy() );
        authRole.setUpdateTime( authRoleBO.getUpdateTime() );

        return authRole;
    }
}
