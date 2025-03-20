package cn.botter.application.convert;

import cn.botter.application.dto.AuthRolePermissionDTO;
import cn.botter.auth.domain.entity.AuthRolePermissionBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthRolePermissionConvert {
    AuthRolePermissionConvert INSTANCE = Mappers.getMapper(AuthRolePermissionConvert.class);

    AuthRolePermissionBO convertDtoToBo(AuthRolePermissionDTO authRolePermissionDTO);
}
