package cn.botter.auth.domain.convert;

import cn.botter.auth.domain.entity.AuthRolePermissionBO;
import cn.botter.auth.infra.basic.entity.AuthRolePermission;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-20T10:29:46+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class AuthRolePermissionConvertImpl implements AuthRolePermissionConvert {

    @Override
    public AuthRolePermission convertAuthPermissionBotoAuthPermission(AuthRolePermissionBO authRolePermissionBO) {
        if ( authRolePermissionBO == null ) {
            return null;
        }

        AuthRolePermission authRolePermission = new AuthRolePermission();

        authRolePermission.setId( authRolePermissionBO.getId() );
        authRolePermission.setRoleId( authRolePermissionBO.getRoleId() );
        authRolePermission.setPermissionId( authRolePermissionBO.getPermissionId() );
        authRolePermission.setIsDeleted( authRolePermissionBO.getIsDeleted() );

        return authRolePermission;
    }
}
