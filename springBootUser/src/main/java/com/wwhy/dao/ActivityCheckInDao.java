package com.wwhy.dao;

import com.wwhy.entity.ActivityCheckInEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityCheckInDao {
    ActivityCheckInEntity findByActivityAndStudent(Long activityId, Long studentId);
    int insertSelective(ActivityCheckInEntity entity);
}
