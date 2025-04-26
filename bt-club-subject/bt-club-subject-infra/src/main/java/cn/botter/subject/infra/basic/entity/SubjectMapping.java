package cn.botter.subject.infra.basic.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 题目分类关系表(SubjectMapping)实体类
 *
 * @author makejava
 * @since 2025-02-23 19:52:48
 */
@Data
public class SubjectMapping implements Serializable {
    private static final long serialVersionUID = -65461354861625835L;
    /**
     * 主键
     */
    private Integer id;
    
    private Integer subjectId;
    
    private Integer categoryId;
    
    private Integer labelId;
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
    /**
     * 是否逻辑删除
     */
    private Integer isDeleted;


}

