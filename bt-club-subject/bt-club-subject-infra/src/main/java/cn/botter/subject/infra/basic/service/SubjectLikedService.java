package cn.botter.subject.infra.basic.service;

import cn.botter.subject.infra.basic.entity.SubjectLiked;

import java.util.List;

/**
 * 题目点赞表 表服务接口
 *
 * @author botter
 * @since 2025-05-04 15:01:32
 */
public interface SubjectLikedService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    SubjectLiked queryById(Long id);

    /**
     * 新增数据
     *
     * @param subjectLiked 实例对象
     * @return 实例对象
     */
    int insert(SubjectLiked subjectLiked);

    /**
     * 修改数据
     *
     * @param subjectLiked 实例对象
     * @return 实例对象
     */
    int update(SubjectLiked subjectLiked);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    /**
     * 根据条件查询角色
     */
    SubjectLiked queryByCondition(SubjectLiked subjectLiked);

    /**
     * 批量插入数据和更新数据
     */
    void batchInsertOrUpdate(List<SubjectLiked> subjectLikedList);

    int countByCondition(SubjectLiked subjectLiked);

    List<SubjectLiked> queryByPage(SubjectLiked subjectLiked, int start, Integer pageSize);
}
