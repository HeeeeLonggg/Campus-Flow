package com.wwhy.service.impl;

import com.wwhy.dao.ActivityDao;
import com.wwhy.dao.ActivityRegistrationDao;
import com.wwhy.entity.ActivityEntity;
import com.wwhy.entity.ActivityRegistrationEntity;
import com.wwhy.service.ActivityRegistrationService;
import com.wwhy.vo.RegistrationResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service("activityRegistrationService")
@Transactional
public class ActivityRegistrationServiceImpl implements ActivityRegistrationService {
    private final ActivityDao activityDao;
    private final ActivityRegistrationDao registrationDao;

    public ActivityRegistrationServiceImpl(ActivityDao activityDao, ActivityRegistrationDao registrationDao) {
        this.activityDao = activityDao;
        this.registrationDao = registrationDao;
    }

    @Override
    public RegistrationResult register(Long activityId, Long studentId) {
        if (activityId == null || studentId == null) return RegistrationResult.failure("activity and student are required");
        ActivityEntity activity = activityDao.selectByPrimaryKey(activityId);
        if (activity == null || !ActivityEntity.STATUS_APPROVED.equals(activity.getStatus())) {
            return RegistrationResult.failure("activity is not approved");
        }
        if (registrationDao.existsRegistered(activityId, studentId) > 0) {
            return RegistrationResult.failure("student has already registered");
        }
        int registered = registrationDao.countRegistered(activityId);
        int capacity = activity.getCapacity() == null ? 0 : activity.getCapacity();
        if (registered >= capacity) return RegistrationResult.failure("activity capacity has been reached");

        ActivityRegistrationEntity entity = new ActivityRegistrationEntity();
        entity.setActivityId(activityId);
        entity.setStudentId(studentId);
        entity.setStatus(ActivityRegistrationEntity.STATUS_REGISTERED);
        registrationDao.insertSelective(entity);
        return RegistrationResult.success(capacity - registered - 1);
    }

    @Override
    public boolean cancel(Long activityId, Long studentId) {
        return activityId != null && studentId != null && registrationDao.cancel(activityId, studentId) > 0;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActivityRegistrationEntity> list(Long activityId) {
        List<ActivityRegistrationEntity> list = registrationDao.selectByActivityId(activityId);
        return list == null ? Collections.<ActivityRegistrationEntity>emptyList() : list;
    }
}
