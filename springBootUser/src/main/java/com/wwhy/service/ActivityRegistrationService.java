package com.wwhy.service;

import com.wwhy.entity.ActivityRegistrationEntity;
import com.wwhy.vo.RegistrationResult;

import java.util.List;

public interface ActivityRegistrationService {
    RegistrationResult register(Long activityId, Long studentId);
    boolean cancel(Long activityId, Long studentId);
    List<ActivityRegistrationEntity> list(Long activityId);
}
