package com.wwhy.service.impl;

import com.wwhy.dao.VenueReservationDao;
import com.wwhy.entity.VenueReservationEntity;
import com.wwhy.service.VenueReservationService;
import com.wwhy.vo.ReservationValidationResult;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service("venueReservationService")
@Transactional
public class VenueReservationServiceImpl implements VenueReservationService {
    private final VenueReservationDao reservationDao;

    public VenueReservationServiceImpl(VenueReservationDao reservationDao) {
        this.reservationDao = reservationDao;
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationValidationResult validate(VenueReservationEntity request) {
        if (request == null || request.getVenueId() == null || request.getStartTime() == null
                || request.getEndTime() == null) {
            return ReservationValidationResult.invalid("venue and time range are required");
        }
        if (!request.getStartTime().before(request.getEndTime())) {
            return ReservationValidationResult.invalid("end time must be after start time");
        }
        List<VenueReservationEntity> conflicts = reservationDao.findConflicts(
                request.getVenueId(), request.getStartTime(), request.getEndTime(), request.getId());
        if (conflicts != null && !conflicts.isEmpty()) {
            return ReservationValidationResult.conflict(conflicts.get(0).getId());
        }
        return ReservationValidationResult.available();
    }

    @Override
    public VenueReservationEntity create(VenueReservationEntity request) {
        ReservationValidationResult result = validate(request);
        if (!result.isAvailable()) {
            throw new IllegalArgumentException(result.getMessage());
        }
        if (request.getOrganizerId() == null) {
            throw new IllegalArgumentException("organizer is required");
        }
        request.setStatus(VenueReservationEntity.STATUS_PENDING);
        reservationDao.insertSelective(request);
        return request;
    }

    @Override
    @Transactional(readOnly = true)
    public List<VenueReservationEntity> list(VenueReservationEntity condition) {
        List<VenueReservationEntity> list = reservationDao.selectAll(condition);
        return list == null ? Collections.<VenueReservationEntity>emptyList() : list;
    }
}
