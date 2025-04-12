package cn.botter.auth.domain.convert;

import cn.botter.auth.domain.entity.AuthPermissionBO;
import cn.botter.auth.infra.basic.entity.AuthPermission;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-04T16:29:34+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.0.z20250331-1358, environment: Java 21.0.6 (Eclipse Adoptium)"
)
public class AuthPermissionConvertImpl implements AuthPermissionConvert {

    @Override
    public AuthPermission convertBoToPermission(AuthPermissionBO authPermissionBO) {
        if ( authPermissionBO == null ) {
            return null;
        }

        AuthPermission authPermission = new AuthPermission();

        authPermission.setCreatedBy( authPermissionBO.getCreatedBy() );
        authPermission.setCreatedTime( authPermissionBO.getCreatedTime() );
        authPermission.setIcon( authPermissionBO.getIcon() );
        authPermission.setId( authPermissionBO.getId() );
        authPermission.setIsDeleted( authPermissionBO.getIsDeleted() );
        authPermission.setMenuUrl( authPermissionBO.getMenuUrl() );
        authPermission.setName( authPermissionBO.getName() );
        authPermission.setParentId( authPermissionBO.getParentId() );
        authPermission.setPermissionKey( authPermissionBO.getPermissionKey() );
        authPermission.setShow( authPermissionBO.getShow() );
        authPermission.setStatus( authPermissionBO.getStatus() );
        authPermission.setType( authPermissionBO.getType() );
        authPermission.setUpdateBy( authPermissionBO.getUpdateBy() );
        authPermission.setUpdateTime( authPermissionBO.getUpdateTime() );

        return authPermission;
    }
}
