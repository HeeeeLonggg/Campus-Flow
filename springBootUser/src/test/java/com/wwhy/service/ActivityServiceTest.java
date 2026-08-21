package com.wwhy.service;

import com.wwhy.dao.ActivityDao;
import com.wwhy.dao.AuditLogDao;
import com.wwhy.entity.ActivityEntity;
import com.wwhy.entity.AuditLogEntity;
import com.wwhy.service.impl.ActivityServiceImpl;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ActivityServiceTest {

    @Test
    public void newActivityStartsPending() {
        FakeActivityDao activityDao = new FakeActivityDao();
        ActivityService service = new ActivityServiceImpl(activityDao, new FakeAuditLogDao());

        ActivityEntity saved = service.create(activity("Campus Hack Night"));

        assertEquals(ActivityEntity.STATUS_PENDING, saved.getStatus());
        assertEquals(ActivityEntity.STATUS_PENDING, activityDao.activity.getStatus());
    }

    @Test
    public void approvalSetsApprovedAndWritesAuditLog() {
        FakeActivityDao activityDao = new FakeActivityDao();
        activityDao.activity = activity("Open Source Workshop");
        activityDao.activity.setId(7L);
        activityDao.activity.setStatus(ActivityEntity.STATUS_PENDING);
        FakeAuditLogDao auditLogDao = new FakeAuditLogDao();
        ActivityService service = new ActivityServiceImpl(activityDao, auditLogDao);

        boolean approved = service.approve(7L, 99L);

        assertEquals(true, approved);
        assertEquals(ActivityEntity.STATUS_APPROVED, activityDao.activity.getStatus());
        assertEquals(1, auditLogDao.logs.size());
        assertEquals("APPROVE", auditLogDao.logs.get(0).getAction());
    }

    private ActivityEntity activity(String title) {
        ActivityEntity activity = new ActivityEntity();
        activity.setTitle(title);
        activity.setVenueId(1L);
        activity.setOrganizerId(10L);
        return activity;
    }

    private static class FakeActivityDao implements ActivityDao {
        private ActivityEntity activity;
        public int insertSelective(ActivityEntity entity) { activity = entity; activity.setId(1L); return 1; }
        public ActivityEntity selectByPrimaryKey(Long id) { return activity; }
        public int updateStatus(Long id, String status) { activity.setStatus(status); return 1; }
        public List<ActivityEntity> selectAll(ActivityEntity condition) { return new ArrayList<ActivityEntity>(); }
    }

    private static class FakeAuditLogDao implements AuditLogDao {
        private final List<AuditLogEntity> logs = new ArrayList<AuditLogEntity>();
        public int insertSelective(AuditLogEntity entity) { logs.add(entity); return 1; }
        public List<AuditLogEntity> selectByActivityId(Long activityId) { return logs; }
    }
}
