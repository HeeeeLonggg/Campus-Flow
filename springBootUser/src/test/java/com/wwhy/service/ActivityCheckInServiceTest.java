package com.wwhy.service;

import com.wwhy.dao.ActivityCheckInDao;
import com.wwhy.dao.CreditRecordDao;
import com.wwhy.entity.ActivityCheckInEntity;
import com.wwhy.entity.CreditRecordEntity;
import com.wwhy.service.impl.ActivityCheckInServiceImpl;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ActivityCheckInServiceTest {
    @Test
    public void noShowCreatesOneNegativeCreditRecord() {
        FakeCheckInDao checkInDao = new FakeCheckInDao();
        FakeCreditDao creditDao = new FakeCreditDao();
        ActivityCheckInService service = new ActivityCheckInServiceImpl(checkInDao, creditDao);

        service.checkIn(3L, 8L, false);
        service.checkIn(3L, 8L, false);

        assertEquals(1, checkInDao.records.size());
        assertEquals(1, creditDao.records.size());
        assertEquals(Integer.valueOf(-1), creditDao.records.get(0).getPoints());
    }

    private static class FakeCheckInDao implements ActivityCheckInDao {
        private final List<ActivityCheckInEntity> records = new ArrayList<ActivityCheckInEntity>();
        public ActivityCheckInEntity findByActivityAndStudent(Long activityId, Long studentId) {
            for (ActivityCheckInEntity item : records) if (activityId.equals(item.getActivityId()) && studentId.equals(item.getStudentId())) return item;
            return null;
        }
        public int insertSelective(ActivityCheckInEntity entity) { records.add(entity); return 1; }
    }

    private static class FakeCreditDao implements CreditRecordDao {
        private final List<CreditRecordEntity> records = new ArrayList<CreditRecordEntity>();
        public int insertSelective(CreditRecordEntity entity) { records.add(entity); return 1; }
        public int existsByActivityAndStudent(Long activityId, Long studentId) { return records.size(); }
        public List<CreditRecordEntity> selectByStudentId(Long studentId) { return records; }
    }
}
