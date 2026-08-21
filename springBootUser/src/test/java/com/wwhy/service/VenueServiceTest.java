package com.wwhy.service;

import com.wwhy.dao.VenueDao;
import com.wwhy.entity.VenueEntity;
import com.wwhy.service.impl.VenueServiceImpl;
import org.junit.Test;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class VenueServiceTest {

    @Test
    public void listReturnsVenuesFromDao() {
        VenueEntity active = venue(1L, VenueEntity.STATUS_ACTIVE);
        InMemoryVenueDao venueDao = new InMemoryVenueDao(Collections.singletonList(active));

        VenueService service = new VenueServiceImpl(venueDao);

        assertEquals(1, service.list(new VenueEntity()).size());
        assertEquals("Main Lecture Hall", service.list(new VenueEntity()).get(0).getName());
    }

    @Test
    public void disabledVenueCannotBeReserved() {
        InMemoryVenueDao venueDao = new InMemoryVenueDao(
                Collections.singletonList(venue(2L, VenueEntity.STATUS_DISABLED)));

        VenueService service = new VenueServiceImpl(venueDao);

        assertFalse(service.canReserve(2L));
    }

    private VenueEntity venue(Long id, Byte status) {
        VenueEntity venue = new VenueEntity();
        venue.setId(id);
        venue.setName("Main Lecture Hall");
        venue.setStatus(status);
        return venue;
    }

    private static class InMemoryVenueDao implements VenueDao {
        private final List<VenueEntity> venues;

        private InMemoryVenueDao(List<VenueEntity> venues) {
            this.venues = new ArrayList<VenueEntity>(venues);
        }

        @Override
        public int insertSelective(VenueEntity entity) {
            venues.add(entity);
            return 1;
        }

        @Override
        public List<VenueEntity> selectAll(VenueEntity condition) {
            return venues;
        }

        @Override
        public VenueEntity selectByPrimaryKey(Long id) {
            for (VenueEntity venue : venues) {
                if (id.equals(venue.getId())) {
                    return venue;
                }
            }
            return null;
        }

        @Override
        public int updateStatus(Long id, Byte status) {
            VenueEntity venue = selectByPrimaryKey(id);
            if (venue == null) {
                return 0;
            }
            venue.setStatus(status);
            return 1;
        }
    }
}
