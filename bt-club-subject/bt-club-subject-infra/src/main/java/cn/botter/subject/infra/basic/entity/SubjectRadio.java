package cn.botter.subject.infra.basic.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 是否逻辑删除(SubjectRadio)实体类
 *
 * @author makejava
 * @since 2025-02-24 15:09:22
 */
@Data
public class SubjectRadio implements Serializable {
    private static final long serialVersionUID = -85750619140485921L;
    /**
     * 主键id
     */
    private Integer id;
    /**
     * 题目id
     */
    private Integer subjectId;
    /**
     * 选项 a,b,c,d....
     */
    private Integer optionType;
    /**
     * 选项内容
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
    
    private Integer isDeleted;




}

