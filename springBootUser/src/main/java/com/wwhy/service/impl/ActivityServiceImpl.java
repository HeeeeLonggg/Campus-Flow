package com.wwhy.service.impl;

import com.wwhy.dao.ActivityDao;
import com.wwhy.dao.AuditLogDao;
import com.wwhy.entity.ActivityEntity;
import com.wwhy.entity.AuditLogEntity;
import com.wwhy.service.ActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service("activityService")
@Transactional
public class ActivityServiceImpl implements ActivityService {
    private final ActivityDao activityDao;
    private final AuditLogDao auditLogDao;

    public ActivityServiceImpl(ActivityDao activityDao, AuditLogDao auditLogDao) {
        this.activityDao = activityDao;
        this.auditLogDao = auditLogDao;
    }

    @Override
    public ActivityEntity create(ActivityEntity activity) {
        if (activity == null || isBlank(activity.getTitle())
                || activity.getVenueId() == null || activity.getOrganizerId() == null) {
            throw new IllegalArgumentException("title, venue and organizer are required");
        }
        activity.setStatus(ActivityEntity.STATUS_PENDING);
        activityDao.insertSelective(activity);
        return activity;
    }

    @Override
    public boolean approve(Long id, Long operatorId) {
        ActivityEntity activity = findPending(id);
        if (activity == null || operatorId == null || activityDao.updateStatus(id, ActivityEntity.STATUS_APPROVED) <= 0) {
            return false;
        }
        writeAudit(id, operatorId, "APPROVE", null);
        return true;
    }

    @Override
    public boolean reject(Long id, Long operatorId, String comment) {
        ActivityEntity activity = findPending(id);
        if (activity == null || operatorId == null || activityDao.updateStatus(id, ActivityEntity.STATUS_REJECTED) <= 0) {
            return false;
        }
        writeAudit(id, operatorId, "REJECT", comment);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActivityEntity> list(ActivityEntity condition) {
        List<ActivityEntity> activities = activityDao.selectAll(condition);
        return activities == null ? Collections.<ActivityEntity>emptyList() : activities;
    }

    private ActivityEntity findPending(Long id) {
        if (id == null) return null;
        ActivityEntity activity = activityDao.selectByPrimaryKey(id);
        return activity != null && ActivityEntity.STATUS_PENDING.equals(activity.getStatus()) ? activity : null;
    }

    private void writeAudit(Long activityId, Long operatorId, String action, String comment) {
        AuditLogEntity log = new AuditLogEntity();
        log.setActivityId(activityId);
        log.setOperatorId(operatorId);
        log.setAction(action);
        log.setComment(comment);
        auditLogDao.insertSelective(log);
    }

    private boolean isBlank(String value) { return value == null || value.trim().length() == 0; }
}
