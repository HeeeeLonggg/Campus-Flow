package com.wwhy.dao;

import com.wwhy.entity.ActivityEntity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityDao {
    int insertSelective(ActivityEntity entity);
    ActivityEntity selectByPrimaryKey(Long id);
    int updateStatus(@Param("id") Long id, @Param("status") String status);
    List<ActivityEntity> selectAll(ActivityEntity condition);
}
