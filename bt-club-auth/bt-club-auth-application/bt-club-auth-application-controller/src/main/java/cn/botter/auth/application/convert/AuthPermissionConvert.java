package cn.botter.auth.application.convert;

import cn.botter.auth.application.dto.AuthPermissionDTO;

import cn.botter.auth.domain.entity.AuthPermissionBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthPermissionConvert {
    AuthPermissionConvert INSTANCE = Mappers.getMapper(AuthPermissionConvert.class);

    AuthPermissionBO convertDtoToBo(AuthPermissionDTO authPermissionDTO);
}
