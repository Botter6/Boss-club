package cn.botter.subject.infra.basic.service.impl;

import cn.botter.subject.infra.basic.entity.SubjectRadio;
import cn.botter.subject.infra.basic.mapper.SubjectRadioDao;
import cn.botter.subject.infra.basic.service.SubjectRadioService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 是否逻辑删除(SubjectRadio)表服务实现类
 *
 * @author makejava
 * @since 2025-02-24 15:09:22
 */
@Service("subjectRadioService")
public class SubjectRadioServiceImpl implements SubjectRadioService {
    @Resource
    private SubjectRadioDao subjectRadioDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public SubjectRadio queryById(Integer id) {
        return this.subjectRadioDao.queryById(id);
    }


    /**
     * 新增数据
     *
     * @param subjectRadio 实例对象
     * @return 实例对象
     */
    @Override
    public SubjectRadio insert(SubjectRadio subjectRadio) {
        this.subjectRadioDao.insert(subjectRadio);
        return subjectRadio;
    }

    /**
     * 修改数据
     *
     * @param subjectRadio 实例对象
     * @return 实例对象
     */
    @Override
    public SubjectRadio update(SubjectRadio subjectRadio) {
        this.subjectRadioDao.update(subjectRadio);
        return this.queryById(subjectRadio.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Integer id) {
        return this.subjectRadioDao.deleteById(id) > 0;
    }

    /**
     * 批量插入
     *
     * @param subjectRadios
     * @return 是否成功
     */
    @Override
    public void bathInsert(List<SubjectRadio> subjectRadios) {
        this.subjectRadioDao.insertBatch(subjectRadios);
    }

    @Override
    public List<SubjectRadio> queryByCondition(SubjectRadio subjectRadio) {
        return this.subjectRadioDao.queryAllByLimit(subjectRadio);
    }
}
