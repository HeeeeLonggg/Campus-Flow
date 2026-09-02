package com.wwhy.service;

import com.wwhy.dao.AnalyticsDao;
import com.wwhy.service.impl.AnalyticsServiceImpl;
import com.wwhy.vo.VenueUtilizationVO;
import org.junit.Test;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.assertEquals;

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
        };
        AnalyticsService service = new AnalyticsServiceImpl(dao);

        List<VenueUtilizationVO> result = service.getVenueUtilization(
                new Date(0L), new Date(8L * 60L * 60L * 1000L));

        assertEquals(1, result.size());
        assertEquals(Double.valueOf(25.0d), result.get(0).getUtilizationRate());
    }
}
