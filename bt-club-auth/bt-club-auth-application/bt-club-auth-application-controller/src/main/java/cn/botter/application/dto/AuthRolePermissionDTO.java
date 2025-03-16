package cn.botter.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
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
/**
     * 创建人
     */
    private String createdBy;
/**
     * 创建时间
     */
    private Date createdTime;
/**
     * 更新人
     */
    private String updateBy;
/**
     * 更新时间
     */
    private Date updateTime;

    private Integer isDeleted;

    private List<Long> roleIds;

}

