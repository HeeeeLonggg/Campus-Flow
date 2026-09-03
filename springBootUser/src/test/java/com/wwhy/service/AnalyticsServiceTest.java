package com.wwhy.service;

import com.wwhy.dao.AnalyticsDao;
import com.wwhy.service.impl.AnalyticsServiceImpl;
import com.wwhy.vo.VenueUtilizationVO;
import com.wwhy.vo.ActivityAnalyticsVO;
import org.junit.Test;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AnalyticsServiceTest {
    @Test
    public void calculatesVenueUtilizationForTimeWindow() {
        AnalyticsDao dao = new AnalyticsDao() {
            public List<VenueUtilizationVO> aggregateVenueUtilization(Date start, Date end) {
                VenueUtilizationVO row = new VenueUtilizationVO();
                row.setVenueId(1L);
                row.setVenueName("Main Lecture Hall");
                row.setReservedMinutes(120L);
                return Arrays.asList(row);
            }
            public List<ActivityAnalyticsVO> aggregateActivityAnalytics(Date start, Date end) { return Arrays.asList(); }
        };
        AnalyticsService service = new AnalyticsServiceImpl(dao);

        List<VenueUtilizationVO> result = service.getVenueUtilization(
                new Date(0L), new Date(8L * 60L * 60L * 1000L));

        assertEquals(1, result.size());
        assertEquals(Double.valueOf(25.0d), result.get(0).getUtilizationRate());
    }

    @Test
    public void returnsEmptyForSubMinuteWindow() {
        AnalyticsDao dao = new AnalyticsDao() {
            public List<VenueUtilizationVO> aggregateVenueUtilization(Date start, Date end) {
                throw new AssertionError("DAO should not be called for an invalid window");
            }
            public List<ActivityAnalyticsVO> aggregateActivityAnalytics(Date start, Date end) { return Arrays.asList(); }
        };
        assertTrue(new AnalyticsServiceImpl(dao).getVenueUtilization(new Date(0L), new Date(59000L)).isEmpty());
    }

    @Test
    public void calculatesRegistrationConversionAndNoShowRates() {
        AnalyticsDao dao = new AnalyticsDao() {
            public List<VenueUtilizationVO> aggregateVenueUtilization(Date start, Date end) { return Arrays.asList(); }
            public List<ActivityAnalyticsVO> aggregateActivityAnalytics(Date start, Date end) {
                return Arrays.asList(new ActivityAnalyticsVO(7L, "Workshop", 20, 10L, 2L));
            }
        };
        AnalyticsService service = new AnalyticsServiceImpl(dao);
        Date start = new Date(0L), end = new Date(60L * 60L * 1000L);
        assertEquals(Double.valueOf(50.0d), service.getRegistrationConversion(start, end).get(0).getRate());
        assertEquals(Double.valueOf(20.0d), service.getNoShowRate(start, end).get(0).getRate());
    }
}
