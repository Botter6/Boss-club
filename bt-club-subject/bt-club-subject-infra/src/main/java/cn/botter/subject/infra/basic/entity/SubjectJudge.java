package cn.botter.subject.infra.basic.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * (SubjectJudge)实体类
 *
 * @author makejava
 * @since 2025-02-24 14:01:20
 */
@Data
public class SubjectJudge implements Serializable {
    private static final long serialVersionUID = -15742030833462648L;
    /**
     * 主键id
     */
    private Integer id;
    /**
     * 题目id
     */
    private Integer subjectId;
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

