package com.wwhy.service;

import com.wwhy.dao.ActivityDao;
import com.wwhy.dao.ActivityRegistrationDao;
import com.wwhy.entity.ActivityEntity;
import com.wwhy.entity.ActivityRegistrationEntity;
import com.wwhy.service.impl.ActivityRegistrationServiceImpl;
import com.wwhy.vo.RegistrationResult;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;

public class ActivityRegistrationServiceTest {

    @Test
    public void registrationFailsWhenCapacityIsReached() {
        FakeActivityDao activityDao = new FakeActivityDao(activity(2));
        FakeRegistrationDao registrationDao = new FakeRegistrationDao();
        registrationDao.registered.add(registration(11L));
        registrationDao.registered.add(registration(12L));
        ActivityRegistrationService service = new ActivityRegistrationServiceImpl(activityDao, registrationDao);

        RegistrationResult result = service.register(1L, 99L);

        assertFalse(result.isSuccess());
        assertEquals("activity capacity has been reached", result.getMessage());
    }

    @Test
    public void duplicateRegistrationFails() {
        FakeActivityDao activityDao = new FakeActivityDao(activity(10));
        FakeRegistrationDao registrationDao = new FakeRegistrationDao();
        registrationDao.registered.add(registration(7L));
        ActivityRegistrationService service = new ActivityRegistrationServiceImpl(activityDao, registrationDao);

        RegistrationResult result = service.register(1L, 7L);

        assertFalse(result.isSuccess());
        assertEquals("student has already registered", result.getMessage());
    }

    private ActivityEntity activity(int capacity) {
        ActivityEntity activity = new ActivityEntity();
        activity.setId(1L);
        activity.setCapacity(capacity);
        activity.setStatus(ActivityEntity.STATUS_APPROVED);
        return activity;
    }

    private ActivityRegistrationEntity registration(Long studentId) {
        ActivityRegistrationEntity registration = new ActivityRegistrationEntity();
        registration.setActivityId(1L);
        registration.setStudentId(studentId);
        registration.setStatus(ActivityRegistrationEntity.STATUS_REGISTERED);
        return registration;
    }

    private static class FakeActivityDao implements ActivityDao {
        private final ActivityEntity activity;
        private FakeActivityDao(ActivityEntity activity) { this.activity = activity; }
        public int insertSelective(ActivityEntity entity) { return 1; }
        public ActivityEntity selectByPrimaryKey(Long id) { return activity; }
        public int updateStatus(Long id, String status) { return 1; }
        public List<ActivityEntity> selectAll(ActivityEntity condition) { return new ArrayList<ActivityEntity>(); }
    }

    private static class FakeRegistrationDao implements ActivityRegistrationDao {
        private final List<ActivityRegistrationEntity> registered = new ArrayList<ActivityRegistrationEntity>();
        public int countRegistered(Long activityId) { return registered.size(); }
        public int existsRegistered(Long activityId, Long studentId) {
            for (ActivityRegistrationEntity item : registered) {
                if (studentId.equals(item.getStudentId()) && ActivityRegistrationEntity.STATUS_REGISTERED.equals(item.getStatus())) return 1;
            }
            return 0;
        }
        public int insertSelective(ActivityRegistrationEntity entity) { registered.add(entity); return 1; }
        public int cancel(Long activityId, Long studentId) { return 1; }
        public List<ActivityRegistrationEntity> selectByActivityId(Long activityId) { return registered; }
    }
}
