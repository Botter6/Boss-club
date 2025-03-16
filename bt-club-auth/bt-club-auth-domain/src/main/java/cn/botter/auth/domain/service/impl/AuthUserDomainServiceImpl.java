package cn.botter.auth.domain.service.impl;

import cn.botter.auth.common.enums.IsDeletedEnum;
import cn.botter.auth.common.enums.UserStatusEnum;
import cn.botter.auth.domain.entity.AuthUserBO;
import cn.botter.auth.entity.AuthUser;
import cn.botter.auth.service.AuthUserService;
import cn.botter.auth.domain.convert.AuthUserConvert;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import cn.botter.auth.domain.service.AuthUserDomainService;

import javax.annotation.Resource;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: service.impl
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-16:02:14
 * @Description: 描述
 * @Version: 1.0
 */
@Service
@Slf4j
public class AuthUserDomainServiceImpl implements AuthUserDomainService {
    @Resource
    private AuthUserService authUserService;
    @Override
    public Integer register(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserConvert.INSTANCE.convertBoToAuthUser(authUserBO);
        /**
         * 用户是否存在
         */
        long response = authUserService.queryUser(authUser);
        if (response > 0) {
            return 0;
        }
        else{
            authUser.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
            authUser.setStatus(UserStatusEnum.OPEN.getCode());
            return authUserService.insert(authUser);
        }
    }

    @Override
    public Boolean update(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserConvert.INSTANCE.convertBoToAuthUser(authUserBO);
        return authUserService.update(authUser)>0;
    }

    @Override
    public Boolean delete(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserConvert.INSTANCE.convertBoToAuthUser(authUserBO);
        authUser.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
        return authUserService.update(authUser) > 0;
    }

    @Override
    public AuthUserBO getUserInfo(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserConvert.INSTANCE.convertBoToAuthUser(authUserBO);
        AuthUser response = authUserService.queryByUserName(authUser);
        AuthUserBO responseBO = AuthUserConvert.INSTANCE.convertAuthUserToBO(response);
        return responseBO;

    }
}
