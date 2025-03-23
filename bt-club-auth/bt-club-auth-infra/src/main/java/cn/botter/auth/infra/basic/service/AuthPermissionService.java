package cn.botter.auth.infra.basic.service;

import cn.botter.auth.infra.basic.entity.AuthPermission;

import java.util.List;


/**
 * (AuthPermission)表服务接口
 *
 * @author makejava
 * @since 2025-03-17 14:04:07
 */
public interface AuthPermissionService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    AuthPermission queryById(Integer id);


    /**
     * 新增数据
     *
     * @param authPermission 实例对象
     * @return 实例对象
     */
    Integer insert(AuthPermission authPermission);

    /**
     * 修改数据
     *
     * @param authPermission 实例对象
     * @return 实例对象
     */
    Integer update(AuthPermission authPermission);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

    List<AuthPermission> queryByConditions(List<Integer> permissionIdList);
}
