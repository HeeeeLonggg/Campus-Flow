package com.wwhy.dao;

import com.wwhy.entity.AuditLogEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogDao {
    int insertSelective(AuditLogEntity entity);
    List<AuditLogEntity> selectByActivityId(Long activityId);
}
