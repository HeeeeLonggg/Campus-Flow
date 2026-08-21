package com.wwhy.service.impl;

import com.wwhy.dao.VenueDao;
import com.wwhy.entity.VenueEntity;
import com.wwhy.service.VenueService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service("venueService")
@Transactional
public class VenueServiceImpl implements VenueService {

    private final VenueDao venueDao;

    public VenueServiceImpl(VenueDao venueDao) {
        this.venueDao = venueDao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<VenueEntity> list(VenueEntity condition) {
        List<VenueEntity> venues = venueDao.selectAll(condition);
        return venues == null ? Collections.<VenueEntity>emptyList() : venues;
    }

    @Override
    public VenueEntity save(VenueEntity venue) {
        validate(venue);
        if (venue.getStatus() == null) {
            venue.setStatus(VenueEntity.STATUS_ACTIVE);
        }
        venueDao.insertSelective(venue);
        return venue;
    }

    @Override
    public boolean updateStatus(Long id, Byte status) {
        if (id == null || (status == null
                || (!VenueEntity.STATUS_ACTIVE.equals(status)
                && !VenueEntity.STATUS_DISABLED.equals(status)))) {
            return false;
        }
        return venueDao.updateStatus(id, status) > 0;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean canReserve(Long id) {
        if (id == null) {
            return false;
        }
        VenueEntity venue = venueDao.selectByPrimaryKey(id);
        return venue != null && VenueEntity.STATUS_ACTIVE.equals(venue.getStatus());
    }

    private void validate(VenueEntity venue) {
        if (venue == null || isBlank(venue.getName()) || isBlank(venue.getLocation())) {
            throw new IllegalArgumentException("venue name and location are required");
        }
        if (venue.getCapacity() == null || venue.getCapacity() <= 0) {
            throw new IllegalArgumentException("venue capacity must be positive");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().length() == 0;
    }
}
