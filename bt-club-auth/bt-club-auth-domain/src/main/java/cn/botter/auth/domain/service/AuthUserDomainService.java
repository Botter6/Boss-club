package cn.botter.auth.domain.service;


import cn.botter.auth.domain.entity.AuthUserBO;
import cn.botter.auth.entity.AuthUser;

public interface AuthUserDomainService {
    /**
     * 实现用户注册功能
     * @param authUserBO
     * @return
     */
    Integer register(AuthUserBO authUserBO);

    Boolean update(AuthUserBO authUserBO);

    Boolean delete(AuthUserBO authUserBO);

    AuthUserBO getUserInfo(AuthUserBO authUserBO);
}
