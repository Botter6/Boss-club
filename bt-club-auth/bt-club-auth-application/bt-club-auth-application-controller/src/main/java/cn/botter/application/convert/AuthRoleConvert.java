package cn.botter.application.convert;

import cn.botter.application.dto.AuthRoleDTO;
import cn.botter.auth.domain.entity.AuthRoleBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthRoleConvert {
    AuthRoleConvert INSTANCE = Mappers.getMapper(AuthRoleConvert.class);


    AuthRoleBO convertDtoToBO(AuthRoleDTO authRoleDTO);
}
