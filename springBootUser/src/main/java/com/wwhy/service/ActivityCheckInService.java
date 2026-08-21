package com.wwhy.service;

import com.wwhy.entity.ActivityCheckInEntity;
import com.wwhy.entity.CreditRecordEntity;
import java.util.List;

public interface ActivityCheckInService {
    ActivityCheckInEntity checkIn(Long activityId, Long studentId, boolean present);
    List<CreditRecordEntity> creditHistory(Long studentId);
}
