package com.wwhy.service;

import com.wwhy.vo.VenueUtilizationVO;
import com.wwhy.vo.ActivityAnalyticsVO;
import java.util.Date;
import java.util.List;

public interface AnalyticsService {
    List<VenueUtilizationVO> getVenueUtilization(Date startTime, Date endTime);
    List<ActivityAnalyticsVO> getRegistrationConversion(Date startTime, Date endTime);
    List<ActivityAnalyticsVO> getNoShowRate(Date startTime, Date endTime);
}
