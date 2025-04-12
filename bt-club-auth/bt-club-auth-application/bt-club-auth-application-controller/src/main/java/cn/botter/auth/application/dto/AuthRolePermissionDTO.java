package cn.botter.auth.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 角色权限关联表(AuthRolePermission)实体类
 *
 * @author makejava
 * @since 2025-03-19 21:26:38
 */
@Data
public class AuthRolePermissionDTO implements Serializable {
    private static final long serialVersionUID = -52202877091462809L;

    private Integer id;
/**
     * 角色id
     */
    private Integer roleId;
/**
     * 权限id
     */
    private Integer permissionId;

    private Integer isDeleted;

    private List<Long> permissionIdList;

}

