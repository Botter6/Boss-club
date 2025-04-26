package cn.botter.subject.application.dto;

import cn.botter.subject.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 是否逻辑删除(SubjectInfo)实体类
 *
 * @author makejava
 * @since 2025-02-24 10:03:03
 */
@Data
public class SubjectInfoDTO extends PageInfo implements Serializable {
    private static final long serialVersionUID = -86452488954345679L;
    /**
     * 主键
     */
    private Integer id;
    /**
     * 题目名称
     */
    private String subjectName;
    /**
     * 题目难度
     */
    private Integer subjectDifficult;
    /**
     * 出题人
     */
    private String settleName;
    /**
     * 题目类型 1单选 2多选 3判断 4简答
     */
    private Integer subjectType;
    /**
     * 题目分数
     */
    private Integer subjectScore;
    /**
     * 题目解析
     */
    private String subjectParse;
    /**
     * 题目答案
     */
    private String subjectAnswer;
    /**
     * 分类id
     */
    private List<Integer> categoryIds;
    /**
     * 标签id
     */
    private List<Integer> labelIds;
    /**
     * 答案类型
     */
    private List<SubjectAnswerListDTO> optionList;
    /**
     * 是否逻辑删除
     */
    private Integer isDeleted;
    /**
     * 标签id
     */
    private Integer labelId;
    /**
     * 分类id
     */
    private Integer categoryId;
    /**
     * 标签名列表
     */
    private List<String> labelName;
    /**
     * 关键词
     */
    private String KeyWord;

    /**
     * 创建人昵称
     */
    private String createUser;

    /**
     * 创建人头像
     */
    private String createUserAvatar;

    /**
     * 题目数量
     */
    private Integer subjectCount;

    /**
     * 是否被当前用户点赞
     */
    private Boolean liked;

    /**
     * 当前题目点赞的数量
     */
    private Integer likedCount;

    /**
     * 下一题
     */
    private Long nextSubjectId;

    /**
     * 上一题
     */
    private Long lastSubjectId;

}

