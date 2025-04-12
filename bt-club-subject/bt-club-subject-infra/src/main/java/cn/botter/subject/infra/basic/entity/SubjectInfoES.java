package cn.botter.subject.infra.basic.entity;


import cn.botter.subject.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.infra.es
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-04-03:14:05
 * @Description: 描述
 * @Version: 1.0
 */

@Data
public class SubjectInfoES extends PageInfo implements Serializable{
    /**
     * 题目id
     */
    private Integer subjectId;
    /**
     * 文档id
     */
    private Long docId;
    /**
     * 题目名称
     */
    private String subjectName;
    /**
     * 题目类型
     */
    private Integer subjectType;
    /**
     * 题目答案
     */
    private String subjectAnswer;
    /**
     * 创建人
     */
    private String createUser;
    /**
     * 创建时间
     */
    private String createTime;
    /**
     * 搜索的关键字
     */
    private String keyWord;
    /**
     * 查询后得到的分数
     */
    private BigDecimal score;
}
