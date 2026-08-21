package com.wwhy.dao;

import com.wwhy.entity.VenueReservationEntity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface VenueReservationDao {
    List<VenueReservationEntity> findConflicts(@Param("venueId") Long venueId,
                                                @Param("startTime") Date startTime,
                                                @Param("endTime") Date endTime,
                                                @Param("excludeId") Long excludeId);
    int insertSelective(VenueReservationEntity entity);
    List<VenueReservationEntity> selectAll(VenueReservationEntity condition);
}
