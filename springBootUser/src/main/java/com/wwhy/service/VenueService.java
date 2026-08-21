package com.wwhy.service;

import com.wwhy.entity.VenueEntity;

import java.util.List;

public interface VenueService {
    List<VenueEntity> list(VenueEntity condition);
    VenueEntity save(VenueEntity venue);
    boolean updateStatus(Long id, Byte status);
    boolean canReserve(Long id);
}
