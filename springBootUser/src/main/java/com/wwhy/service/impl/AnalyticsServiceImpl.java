package com.wwhy.service.impl;

import com.wwhy.dao.AnalyticsDao;
import com.wwhy.service.AnalyticsService;
import com.wwhy.vo.VenueUtilizationVO;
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
        if (startTime == null || endTime == null || !startTime.before(endTime)) return Collections.emptyList();
        long windowMinutes = (endTime.getTime() - startTime.getTime()) / 60000L;
        List<VenueUtilizationVO> result = analyticsDao.aggregateVenueUtilization(startTime, endTime);
        if (result == null) return Collections.emptyList();
        for (VenueUtilizationVO item : result) {
            long reserved = item.getReservedMinutes() == null ? 0L : item.getReservedMinutes();
            item.setUtilizationRate(Math.round(reserved * 1000.0d / windowMinutes) / 10.0d);
        }
        return result;
    }
}
