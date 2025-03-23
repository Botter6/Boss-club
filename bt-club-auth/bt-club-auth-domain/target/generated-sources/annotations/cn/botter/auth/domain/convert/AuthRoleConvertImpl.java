package cn.botter.auth.domain.convert;

import cn.botter.auth.domain.entity.AuthRoleBO;
import cn.botter.auth.infra.basic.entity.AuthRole;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-20T22:02:32+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class AuthRoleConvertImpl implements AuthRoleConvert {

    @Override
    public AuthRole convertBoToRole(AuthRoleBO authRoleBO) {
        if ( authRoleBO == null ) {
            return null;
        }

        AuthRole authRole = new AuthRole();

        authRole.setId( authRoleBO.getId() );
        authRole.setRoleName( authRoleBO.getRoleName() );
        authRole.setRoleKey( authRoleBO.getRoleKey() );
        authRole.setCreatedBy( authRoleBO.getCreatedBy() );
        authRole.setCreatedTime( authRoleBO.getCreatedTime() );
        authRole.setUpdateBy( authRoleBO.getUpdateBy() );
        authRole.setUpdateTime( authRoleBO.getUpdateTime() );
        authRole.setIsDeleted( authRoleBO.getIsDeleted() );

        return authRole;
    }
}
