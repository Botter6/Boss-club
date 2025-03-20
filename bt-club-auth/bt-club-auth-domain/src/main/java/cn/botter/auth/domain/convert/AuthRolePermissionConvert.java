package cn.botter.auth.domain.convert;

import cn.botter.auth.domain.entity.AuthRolePermissionBO;
import cn.botter.auth.infra.basic.entity.AuthRolePermission;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public interface AuthRolePermissionConvert {
    AuthRolePermissionConvert INSTANCE = Mappers.getMapper(AuthRolePermissionConvert.class);
    /**
     * AuthPermissionBO转换为AuthPermission
     */
    AuthRolePermission convertAuthPermissionBotoAuthPermission(AuthRolePermissionBO authRolePermissionBO);


}
