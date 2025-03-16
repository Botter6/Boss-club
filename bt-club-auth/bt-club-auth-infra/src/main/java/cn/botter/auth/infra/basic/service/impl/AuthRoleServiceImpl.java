package cn.botter.auth.infra.basic.service.impl;

import cn.botter.auth.infra.basic.entity.AuthRole;
import cn.botter.auth.infra.basic.mapper.AuthRoleDao;
import cn.botter.auth.infra.basic.service.AuthRoleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * (AuthRole)表服务实现类
 *
 * @author makejava
 * @since 2025-03-17 08:23:23
 */
@Service("authRoleService")
public class AuthRoleServiceImpl implements AuthRoleService {
    @Resource
    private AuthRoleDao authRoleDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public AuthRole queryById(Integer id) {
        return this.authRoleDao.queryById(id);
    }



    /**
     * 新增数据
     *
     * @param authRole 实例对象
     * @return 实例对象
     */
    @Override
    public Integer insert(AuthRole authRole) {
        return this.authRoleDao.insert(authRole);
    }

    /**
     * 修改数据
     *
     * @param authRole 实例对象
     * @return 实例对象
     */
    @Override
    public Integer update(AuthRole authRole) {
        return this.authRoleDao.update(authRole);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer id) {
        return this.authRoleDao.deleteById(id) > 0;
    }

    @Override
    public AuthRole queryContains(AuthRole authRole) {
        return this.authRoleDao.queryAllByLimit(authRole);
    }
}
