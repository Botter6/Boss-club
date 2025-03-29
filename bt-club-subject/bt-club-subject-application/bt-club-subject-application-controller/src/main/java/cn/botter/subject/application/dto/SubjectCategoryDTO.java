package cn.botter.subject.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * (SubjectCategory)实体类
 *
 * @author makejava
 * @since 2025-02-20 18:41:16
 */

@Data
public class SubjectCategoryDTO implements Serializable {
    private static final long serialVersionUID = 253259913563070671L;
    /**
     * 主键
     */
    private Integer id;
    /**
     * 分类名称
     */
    private String categoryName;
    /**
     * 分类的类型
     */
    private Integer categoryType;
    /**
     * 分类的图标
     */
    private String imageUrl;
    /**
     * 父级id
     */
    private Integer parentId;

    /**
     * 数量
     */
    private Integer count;

    /**
     * 标签bo数量
     */
    private List<SubjectLabelDTO> labelDTOList;


}

