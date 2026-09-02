package com.wwhy.service;

import com.wwhy.vo.VenueUtilizationVO;
import java.util.Date;
import java.util.List;

public interface AnalyticsService {
    List<VenueUtilizationVO> getVenueUtilization(Date startTime, Date endTime);
}
