package cn.botter.auth.domain.service;


import cn.botter.auth.domain.entity.AuthRolePermissionBO;

public interface AuthRolePermissionDomainService {

    /**
     * 用户角色权限添加功能
     * @param authRolePermissionBO
     * @return
     */
    Boolean add(AuthRolePermissionBO authRolePermissionBO);
}
