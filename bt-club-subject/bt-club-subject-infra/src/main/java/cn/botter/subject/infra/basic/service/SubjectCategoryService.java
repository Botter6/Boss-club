package cn.botter.subject.infra.basic.service;

import cn.botter.subject.infra.basic.entity.SubjectCategory;

import java.util.List;

/**
 * (SubjectCategory)表服务接口
 *
 * @author makejava
 * @since 2025-02-20 18:41:17
 */
public interface SubjectCategoryService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    SubjectCategory queryById(Integer id);

    /**
     * 新增数据
     *
     * @param subjectCategory 实例对象
     * @return 实例对象
     */
    SubjectCategory insert(SubjectCategory subjectCategory);

    /**
     * 修改数据
     *
     * @param subjectCategory 实例对象
     * @return 实例对象
     */
    int update(SubjectCategory subjectCategory);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);

    /**
     * 查询岗位大类
     * @return
     */

    List<SubjectCategory> queryCategory(SubjectCategory subjectCategory);

    /**
     * 删除分类
     * @param subjectCategory
     * @return
     */
    Boolean delete(SubjectCategory subjectCategory);

    Integer querySubjectCount(Integer id);
}
