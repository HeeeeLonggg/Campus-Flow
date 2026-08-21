package com.wwhy.dao;

import com.wwhy.entity.ActivityRegistrationEntity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRegistrationDao {
    int countRegistered(Long activityId);
    int existsRegistered(@Param("activityId") Long activityId, @Param("studentId") Long studentId);
    int insertSelective(ActivityRegistrationEntity entity);
    int cancel(@Param("activityId") Long activityId, @Param("studentId") Long studentId);
    List<ActivityRegistrationEntity> selectByActivityId(Long activityId);
}
