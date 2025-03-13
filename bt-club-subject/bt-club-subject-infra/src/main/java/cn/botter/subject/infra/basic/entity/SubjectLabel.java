package cn.botter.subject.infra.basic.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * (SubjectLabel)实体类
 *
 * @author makejava
 * @since 2025-02-23 17:24:10
 */
@Data
public class SubjectLabel implements Serializable {
    private static final long serialVersionUID = -20119431694078075L;
    /**
     * 主键
     */
    private Integer id;
    /**
     * 标签名称
     */
    private String labelName;
    /**
     * 排序权重
     */
    private Integer sortNum;
    /**
     * 分类id
     */
    private Integer categoryId;
    /**
     * 创建人
     */
    private String createBy;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 更新人
     */
    private String updatedBy;
    /**
     * 更新时间
     */
    private Date updatedTime;
    /**
     * 是否逻辑删除
     */
    private Integer isDeleted;



}

