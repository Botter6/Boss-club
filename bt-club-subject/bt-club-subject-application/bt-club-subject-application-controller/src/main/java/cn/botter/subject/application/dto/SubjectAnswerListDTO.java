package cn.botter.subject.application.dto;

import lombok.Data;

@Data
public class SubjectAnswerListDTO {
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


    /**
     * 题目答案
     */
    private String subjectAnswer;
}
