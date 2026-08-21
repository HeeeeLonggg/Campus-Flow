package com.wwhy.service.impl;

import com.wwhy.dao.ActivityCheckInDao;
import com.wwhy.dao.CreditRecordDao;
import com.wwhy.entity.ActivityCheckInEntity;
import com.wwhy.entity.CreditRecordEntity;
import com.wwhy.service.ActivityCheckInService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service("activityCheckInService")
@Transactional
public class ActivityCheckInServiceImpl implements ActivityCheckInService {
    private final ActivityCheckInDao checkInDao;
    private final CreditRecordDao creditRecordDao;

    public ActivityCheckInServiceImpl(ActivityCheckInDao checkInDao, CreditRecordDao creditRecordDao) {
        this.checkInDao = checkInDao;
        this.creditRecordDao = creditRecordDao;
    }

    @Override
    public ActivityCheckInEntity checkIn(Long activityId, Long studentId, boolean present) {
        if (activityId == null || studentId == null) throw new IllegalArgumentException("activity and student are required");
        ActivityCheckInEntity existing = checkInDao.findByActivityAndStudent(activityId, studentId);
        if (existing != null) return existing;

        ActivityCheckInEntity record = new ActivityCheckInEntity();
        record.setActivityId(activityId);
        record.setStudentId(studentId);
        record.setStatus(present ? ActivityCheckInEntity.STATUS_PRESENT : ActivityCheckInEntity.STATUS_NO_SHOW);
        checkInDao.insertSelective(record);

        if (!present && creditRecordDao.existsByActivityAndStudent(activityId, studentId) == 0) {
            CreditRecordEntity credit = new CreditRecordEntity();
            credit.setActivityId(activityId);
            credit.setStudentId(studentId);
            credit.setPoints(-1);
            credit.setReason("activity no-show");
            creditRecordDao.insertSelective(credit);
        }
        return record;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CreditRecordEntity> creditHistory(Long studentId) {
        List<CreditRecordEntity> records = creditRecordDao.selectByStudentId(studentId);
        return records == null ? Collections.<CreditRecordEntity>emptyList() : records;
    }
}
