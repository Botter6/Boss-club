package cn.botter.auth.domain.service.impl;

import cn.botter.auth.infra.basic.entity.AuthRole;
import cn.botter.auth.infra.basic.entity.AuthUser;
import cn.botter.auth.infra.basic.entity.AuthUserRole;
import cn.botter.auth.infra.basic.service.AuthRoleService;
import cn.botter.auth.infra.basic.service.AuthUserRoleService;
import cn.botter.auth.infra.basic.service.AuthUserService;
import cn.botter.auth.common.enums.IsDeletedEnum;
import cn.botter.auth.common.enums.UserStatusEnum;
import cn.botter.auth.domain.contants.AuthConstant;
import cn.botter.auth.domain.convert.AuthUserConvert;
import cn.botter.auth.domain.entity.AuthUserBO;
import cn.botter.auth.domain.service.AuthUserDomainService;
import cn.dev33.satoken.secure.SaSecureUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
@Transactional(rollbackFor = Exception.class)
public class AuthUserDomainServiceImpl implements AuthUserDomainService {
    @Resource
    private AuthUserService authUserService;
    @Resource
    private AuthRoleService authRoleService;
    @Resource
    private AuthUserRoleService authUserRoleService;

    private static String salt = SaSecureUtil.sha256("botter");
    @Override
    public Integer register(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserConvert.INSTANCE.convertBoToAuthUser(authUserBO);
        /**
         * 用户是否存在
         */
        long response = authUserService.queryUser(authUser);
        if (response == 0) {
            authUser.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
            authUser.setStatus(UserStatusEnum.OPEN.getCode());
            /*新增用户时，将用户角色初始化成普通角色*/
            AuthRole authRole = new AuthRole();
            authRole.setRoleKey(AuthConstant.NORMAL_USER);
            AuthRole authRoleResult =  authRoleService.queryContains(authRole);
            /*对用户密码进行加密*/
            authUser.setPassword(SaSecureUtil.md5BySalt(authUser.getPassword(),salt));
            authUserService.insert(authUser);
            AuthUserRole authUserRole = new AuthUserRole();
            authUserRole.setUserId(authUser.getId());
            authUserRole.setRoleId(authRoleResult.getId());
            authUserRole.setIsDeleted(IsDeletedEnum.UN_DELETED.getCode());
            authUserRoleService.insert(authUserRole);
            return 1;
        }
        else{
            return 0;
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
        authUser.setIsDeleted(IsDeletedEnum.DELETED.getCode());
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
