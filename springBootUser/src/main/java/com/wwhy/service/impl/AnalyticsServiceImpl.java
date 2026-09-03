package com.wwhy.service.impl;

import com.wwhy.dao.AnalyticsDao;
import com.wwhy.service.AnalyticsService;
import com.wwhy.vo.VenueUtilizationVO;
import com.wwhy.vo.ActivityAnalyticsVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service("analyticsService")
@Transactional(readOnly = true)
public class AnalyticsServiceImpl implements AnalyticsService {
    private final AnalyticsDao analyticsDao;

    public AnalyticsServiceImpl(AnalyticsDao analyticsDao) { this.analyticsDao = analyticsDao; }

    @Override
    public List<VenueUtilizationVO> getVenueUtilization(java.util.Date startTime, java.util.Date endTime) {
        if (!validWindow(startTime, endTime)) return Collections.emptyList();
        long windowMinutes = (endTime.getTime() - startTime.getTime()) / 60000L;
        List<VenueUtilizationVO> result = analyticsDao.aggregateVenueUtilization(startTime, endTime);
        if (result == null) return Collections.emptyList();
        for (VenueUtilizationVO item : result) {
            long reserved = item.getReservedMinutes() == null ? 0L : item.getReservedMinutes();
            item.setUtilizationRate(Math.round(reserved * 1000.0d / windowMinutes) / 10.0d);
        }
        return result;
    }

    @Override
    public List<ActivityAnalyticsVO> getRegistrationConversion(java.util.Date startTime, java.util.Date endTime) {
        return activityRates(startTime, endTime, false);
    }

    @Override
    public List<ActivityAnalyticsVO> getNoShowRate(java.util.Date startTime, java.util.Date endTime) {
        return activityRates(startTime, endTime, true);
    }

    private List<ActivityAnalyticsVO> activityRates(java.util.Date startTime, java.util.Date endTime, boolean noShow) {
        if (!validWindow(startTime, endTime)) return Collections.emptyList();
        List<ActivityAnalyticsVO> result = analyticsDao.aggregateActivityAnalytics(startTime, endTime);
        if (result == null) return Collections.emptyList();
        for (ActivityAnalyticsVO item : result) {
            long registered = item.getRegisteredCount() == null ? 0L : item.getRegisteredCount();
            double numerator = noShow ? (item.getNoShowCount() == null ? 0L : item.getNoShowCount()) : registered;
            double denominator = noShow ? registered : (item.getCapacity() == null ? 0L : item.getCapacity());
            item.setRate(denominator <= 0 ? 0.0d : Math.round(numerator * 1000.0d / denominator) / 10.0d);
        }
        return result;
    }

    private boolean validWindow(java.util.Date startTime, java.util.Date endTime) {
        return startTime != null && endTime != null && startTime.before(endTime)
                && (endTime.getTime() - startTime.getTime()) >= 60000L;
    }
}
