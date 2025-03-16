package cn.botter.auth.domain.service;


import cn.botter.auth.domain.entity.AuthRoleBO;
import org.springframework.stereotype.Service;

public interface AuthRoleDomainService {
    /**
     * 实现用户角色新增功能
     * @param authRoleBO
     * @return Boolean
     */
    Boolean add(AuthRoleBO authRoleBO);

    /**
     * 实现用户角色修改功能
     * @param authRoleBO
     * @return
     */
    Boolean update(AuthRoleBO authRoleBO);

    /**
     * 实现用户角色逻辑删除功能
     * @param authRoleBO
     * @return
     */

    Boolean delete(AuthRoleBO authRoleBO);

}
