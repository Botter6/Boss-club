package cn.botter.subject.domain.entity;

import lombok.Data;

@Data
public class SubjectAnswerBO {
    /**
     * 题目类型
     */
    private Integer optionType;

    /**
     * 题目内容
     */
    private String optionContent;

    /**
     * 题目是否正确
     */
    private Integer isCorrect;

}
