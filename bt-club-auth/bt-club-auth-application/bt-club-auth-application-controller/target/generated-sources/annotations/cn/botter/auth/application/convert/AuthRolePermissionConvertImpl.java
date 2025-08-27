package cn.botter.auth.application.convert;

import cn.botter.auth.application.dto.AuthRolePermissionDTO;
import cn.botter.auth.domain.entity.AuthRolePermissionBO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-05-07T11:49:02+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_441 (Oracle Corporation)"
)
public class AuthRolePermissionConvertImpl implements AuthRolePermissionConvert {

    @Override
    public AuthRolePermissionBO convertDtoToBo(AuthRolePermissionDTO authRolePermissionDTO) {
        if ( authRolePermissionDTO == null ) {
            return null;
        }

        AuthRolePermissionBO authRolePermissionBO = new AuthRolePermissionBO();

        authRolePermissionBO.setId( authRolePermissionDTO.getId() );
        authRolePermissionBO.setRoleId( authRolePermissionDTO.getRoleId() );
        authRolePermissionBO.setPermissionId( authRolePermissionDTO.getPermissionId() );
        authRolePermissionBO.setIsDeleted( authRolePermissionDTO.getIsDeleted() );
        List<Long> list = authRolePermissionDTO.getPermissionIdList();
        if ( list != null ) {
            authRolePermissionBO.setPermissionIdList( new ArrayList<Long>( list ) );
        }

        return authRolePermissionBO;
    }
}
