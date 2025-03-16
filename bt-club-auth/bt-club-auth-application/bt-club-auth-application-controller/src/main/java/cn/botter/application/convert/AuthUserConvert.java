package cn.botter.application.convert;

import cn.botter.application.dto.AuthUserDTO;

import cn.botter.auth.domain.entity.AuthUserBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public interface AuthUserConvert {
    AuthUserConvert INSTANCE = Mappers.getMapper(AuthUserConvert.class);

    /**
     * AuthUserDTO转换为AuthUserBO
     */

    AuthUserBO convertDtoToBO(AuthUserDTO authUserDTO);

    AuthUserDTO convertBoToDto(AuthUserBO getUserBO);
}
