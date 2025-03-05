package cn.botter.subject.infra.basic.service;

import cn.botter.subject.infra.basic.entity.SubjectRadio;

import java.util.List;

/**
 * 是否逻辑删除(SubjectRadio)表服务接口
 *
 * @author makejava
 * @since 2025-02-24 15:09:22
 */
public interface SubjectRadioService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    SubjectRadio queryById(Integer id);


    /**
     * 新增数据
     *
     * @param subjectRadio 实例对象
     * @return 实例对象
     */
    SubjectRadio insert(SubjectRadio subjectRadio);

    /**
     * 修改数据
     *
     * @param subjectRadio 实例对象
     * @return 实例对象
     */
    SubjectRadio update(SubjectRadio subjectRadio);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Integer id);


    /**
     * 批量插入
     *
     * @param subjectRadios
     * @return 是否成功
     */
    void bathInsert(List<SubjectRadio> subjectRadios);

    List<SubjectRadio> queryByCondition(SubjectRadio subjectRadio);
}
