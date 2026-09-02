package com.wwhy.dao;

import com.wwhy.vo.VenueUtilizationVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;

@Repository
public interface AnalyticsDao {
    List<VenueUtilizationVO> aggregateVenueUtilization(@Param("startTime") Date startTime,
                                                        @Param("endTime") Date endTime);
}
