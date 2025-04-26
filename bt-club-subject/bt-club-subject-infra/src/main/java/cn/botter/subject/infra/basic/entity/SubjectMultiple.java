package cn.botter.subject.infra.basic.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * (SubjectMultiple)实体类
 *
 * @author makejava
 * @since 2025-02-24 14:01:56
 */
@Data
public class SubjectMultiple implements Serializable {
    private static final long serialVersionUID = 115894141443783105L;
    /**
     * 主键id
     */
    private Integer id;
    /**
     * 题目id
     */
    private Integer subjectId;
    /**
     * 选项类型
     */
    private Integer optionType;
    /**
     * 选项类容
     */
    private String optionContent;
    /**
     * 是否正确
     */
    private Integer isCorrect;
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

