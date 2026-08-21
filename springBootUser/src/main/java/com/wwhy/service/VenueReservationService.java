package com.wwhy.service;

import com.wwhy.entity.VenueReservationEntity;
import com.wwhy.vo.ReservationValidationResult;

import java.util.List;

public interface VenueReservationService {
    ReservationValidationResult validate(VenueReservationEntity request);
    VenueReservationEntity create(VenueReservationEntity request);
    List<VenueReservationEntity> list(VenueReservationEntity condition);
}
