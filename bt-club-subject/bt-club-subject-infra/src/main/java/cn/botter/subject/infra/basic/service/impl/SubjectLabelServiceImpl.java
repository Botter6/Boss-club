package cn.botter.subject.infra.basic.service.impl;

import cn.botter.subject.infra.basic.entity.SubjectLabel;
import cn.botter.subject.infra.basic.mapper.SubjectLabelDao;
import cn.botter.subject.infra.basic.service.SubjectLabelService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * (SubjectLabel)表服务实现类
 *
 * @author makejava
 * @since 2025-02-23 17:24:10
 */
@Service("subjectLabelService")
public class SubjectLabelServiceImpl implements SubjectLabelService {
    @Resource
    private SubjectLabelDao subjectLabelDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public SubjectLabel queryById(Integer id) {
        return this.subjectLabelDao.queryById(id);
    }


    /**
     * 新增数据
     *
     * @param subjectLabel 实例对象
     * @return 实例对象
     */
    @Override
    public Boolean insert(SubjectLabel subjectLabel) {
        int count =  this.subjectLabelDao.insert(subjectLabel) ;
        return count == 1;
    }

    /**
     * 修改数据
     *
     * @param subjectLabel 实例对象
     * @return 实例对象
     */
    @Override
    public Boolean update(SubjectLabel subjectLabel) {
        int count = this.subjectLabelDao.update(subjectLabel);
        return count == 1;
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public Boolean deleteById(Integer id) {
        return this.subjectLabelDao.deleteById(id) > 0;
    }

    @Override
    public List<SubjectLabel> batchQueryById(List<Integer> labelIdList) {
        return this.subjectLabelDao.batchQueryById(labelIdList);
    }

    @Override
    public List<SubjectLabel> queryCondition(SubjectLabel subjectLabel) {
        return this.subjectLabelDao.queryAllByLimit(subjectLabel);

    }
}
