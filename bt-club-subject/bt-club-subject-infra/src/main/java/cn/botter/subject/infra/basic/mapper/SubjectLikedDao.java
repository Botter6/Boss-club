package cn.botter.subject.infra.basic.mapper;

import cn.botter.subject.infra.basic.entity.SubjectLiked;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 题目点赞表 表数据库访问层
 *
 * @author botter
 * @since 2025-05-04 15:01:32
 */
@Repository
public interface SubjectLikedDao extends BaseMapper<SubjectLiked> {

    void batchInsertOrUpdate(@Param("entities") List<SubjectLiked> subjectLikedList);

    int countByCondition(SubjectLiked subjectLiked);

    List<SubjectLiked> queryByPage(@Param("entity") SubjectLiked subjectLiked,
                                   @Param("start") int start,
                                   @Param("pageSize") Integer pageSize);
}

