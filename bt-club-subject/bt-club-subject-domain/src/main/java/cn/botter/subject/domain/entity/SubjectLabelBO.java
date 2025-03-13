package cn.botter.subject.domain.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * (SubjectLabelDTO)实体类
 *
 * @author makejava
 * @since 2025-02-23 17:24:10
 */
@Data
public class SubjectLabelBO implements Serializable {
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
}

