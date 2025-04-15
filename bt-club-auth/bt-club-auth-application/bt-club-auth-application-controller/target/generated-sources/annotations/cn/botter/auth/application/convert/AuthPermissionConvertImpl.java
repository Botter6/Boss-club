package cn.botter.auth.application.convert;

import cn.botter.auth.application.dto.AuthPermissionDTO;
import cn.botter.auth.domain.entity.AuthPermissionBO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-04-04T16:29:35+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.42.0.z20250331-1358, environment: Java 21.0.6 (Eclipse Adoptium)"
)
public class AuthPermissionConvertImpl implements AuthPermissionConvert {

    @Override
    public AuthPermissionBO convertDtoToBo(AuthPermissionDTO authPermissionDTO) {
        if ( authPermissionDTO == null ) {
            return null;
        }

        AuthPermissionBO authPermissionBO = new AuthPermissionBO();

        authPermissionBO.setCreatedBy( authPermissionDTO.getCreatedBy() );
        authPermissionBO.setCreatedTime( authPermissionDTO.getCreatedTime() );
        authPermissionBO.setIcon( authPermissionDTO.getIcon() );
        authPermissionBO.setId( authPermissionDTO.getId() );
        authPermissionBO.setIsDeleted( authPermissionDTO.getIsDeleted() );
        authPermissionBO.setMenuUrl( authPermissionDTO.getMenuUrl() );
        authPermissionBO.setName( authPermissionDTO.getName() );
        authPermissionBO.setParentId( authPermissionDTO.getParentId() );
        authPermissionBO.setPermissionKey( authPermissionDTO.getPermissionKey() );
        authPermissionBO.setShow( authPermissionDTO.getShow() );
        authPermissionBO.setStatus( authPermissionDTO.getStatus() );
        authPermissionBO.setType( authPermissionDTO.getType() );
        authPermissionBO.setUpdateBy( authPermissionDTO.getUpdateBy() );
        authPermissionBO.setUpdateTime( authPermissionDTO.getUpdateTime() );

        return authPermissionBO;
    }
}
