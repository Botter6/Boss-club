package cn.botter.auth.domain.convert;

import cn.botter.auth.domain.entity.AuthRolePermissionBO;
import cn.botter.auth.infra.basic.entity.AuthRolePermission;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-04T16:29:33+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.0.z20250331-1358, environment: Java 21.0.6 (Eclipse Adoptium)"
)
public class AuthRolePermissionConvertImpl implements AuthRolePermissionConvert {

    @Override
    public AuthRolePermission convertAuthPermissionBotoAuthPermission(AuthRolePermissionBO authRolePermissionBO) {
        if ( authRolePermissionBO == null ) {
            return null;
        }

        AuthRolePermission authRolePermission = new AuthRolePermission();

        authRolePermission.setId( authRolePermissionBO.getId() );
        authRolePermission.setIsDeleted( authRolePermissionBO.getIsDeleted() );
        authRolePermission.setPermissionId( authRolePermissionBO.getPermissionId() );
        authRolePermission.setRoleId( authRolePermissionBO.getRoleId() );

        return authRolePermission;
    }
}
