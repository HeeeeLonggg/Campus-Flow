package com.wwhy.service;

import com.wwhy.dao.VenueReservationDao;
import com.wwhy.entity.VenueReservationEntity;
import com.wwhy.vo.ReservationValidationResult;
import com.wwhy.service.impl.VenueReservationServiceImpl;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class VenueReservationServiceTest {

    @Test
    public void overlappingReservationIsRejected() {
        VenueReservationEntity existing = reservation(10L, "09:00", "10:00");
        VenueReservationService service = new VenueReservationServiceImpl(
                new InMemoryReservationDao(existing));

        ReservationValidationResult result = service.validate(reservation(null, "09:30", "10:30"));

        assertFalse(result.isAvailable());
        assertEquals(Long.valueOf(10L), result.getConflictingReservationId());
    }

    @Test
    public void adjacentReservationsDoNotConflict() {
        VenueReservationEntity existing = reservation(10L, "09:00", "10:00");
        VenueReservationService service = new VenueReservationServiceImpl(
                new InMemoryReservationDao(existing));

        ReservationValidationResult result = service.validate(reservation(null, "10:00", "11:00"));

        assertTrue(result.isAvailable());
    }

    private VenueReservationEntity reservation(Long id, String start, String end) {
        VenueReservationEntity reservation = new VenueReservationEntity();
        reservation.setId(id);
        reservation.setVenueId(1L);
        reservation.setOrganizerId(2L);
        reservation.setStartTime(time(start));
        reservation.setEndTime(time(end));
        reservation.setStatus(VenueReservationEntity.STATUS_APPROVED);
        return reservation;
    }

    private Date time(String value) {
        String[] parts = value.split(":");
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(java.util.Calendar.HOUR_OF_DAY, Integer.parseInt(parts[0]));
        calendar.set(java.util.Calendar.MINUTE, Integer.parseInt(parts[1]));
        calendar.set(java.util.Calendar.SECOND, 0);
        calendar.set(java.util.Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    private static class InMemoryReservationDao implements VenueReservationDao {
        private final List<VenueReservationEntity> reservations;

        private InMemoryReservationDao(VenueReservationEntity... reservations) {
            this.reservations = new ArrayList<VenueReservationEntity>(Arrays.asList(reservations));
        }

        @Override
        public List<VenueReservationEntity> findConflicts(Long venueId, Date startTime, Date endTime, Long excludeId) {
            List<VenueReservationEntity> conflicts = new ArrayList<VenueReservationEntity>();
            for (VenueReservationEntity current : reservations) {
                if (!venueId.equals(current.getVenueId()) || (excludeId != null && excludeId.equals(current.getId()))) {
                    continue;
                }
                if (current.getStartTime().before(endTime) && current.getEndTime().after(startTime)
                        && VenueReservationEntity.isActiveStatus(current.getStatus())) {
                    conflicts.add(current);
                }
            }
            return conflicts;
        }

        @Override
        public int insertSelective(VenueReservationEntity entity) { reservations.add(entity); return 1; }

        @Override
        public List<VenueReservationEntity> selectAll(VenueReservationEntity condition) { return reservations; }
    }
}
