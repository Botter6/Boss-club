package cn.botter.subject.infra.basic.service;

import cn.botter.subject.infra.basic.entity.SubjectLabel;

import java.util.List;

/**
 * (SubjectLabel)表服务接口
 *
 * @author makejava
 * @since 2025-02-23 17:24:10
 */
public interface SubjectLabelService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    SubjectLabel queryById(Integer id);



    /**
     * 新增数据
     *
     * @param subjectLabel 实例对象
     * @return 实例对象
     */
    Boolean insert(SubjectLabel subjectLabel);

    /**
     * 修改数据
     *
     * @param subjectLabel 实例对象
     * @return 实例对象
     */
    Boolean update(SubjectLabel subjectLabel);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    Boolean deleteById(Integer id);

    List<SubjectLabel> batchQueryById(List<Integer> labelIdList);

    List<SubjectLabel> queryCondition(SubjectLabel subjectLabel);
}
