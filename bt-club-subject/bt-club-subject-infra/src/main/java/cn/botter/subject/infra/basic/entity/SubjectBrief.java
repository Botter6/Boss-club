package cn.botter.subject.infra.basic.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * (SubjectBrief)实体类
 *
 * @author makejava
 * @since 2025-02-24 14:00:49
 */
@Data
public class SubjectBrief implements Serializable {
    private static final long serialVersionUID = -94653416436606378L;
    /**
     * 主键id
     */
    private Integer id;
    /**
     * 题目id
     */
    private Integer subjectId;
    /**
     * 题目答案
     */
    private String subjectAnswer;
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

