package cn.botter.auth.domain.service;


import cn.botter.auth.domain.entity.AuthUserBO;
import cn.dev33.satoken.stp.SaTokenInfo;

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

    SaTokenInfo doLogin(String validCode);
}
