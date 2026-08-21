package com.wwhy.vo;

public class ReservationValidationResult {
    private final boolean available;
    private final Long conflictingReservationId;
    private final String message;

    private ReservationValidationResult(boolean available, Long conflictingReservationId, String message) {
        this.available = available;
        this.conflictingReservationId = conflictingReservationId;
        this.message = message;
    }

    public static ReservationValidationResult available() {
        return new ReservationValidationResult(true, null, "venue is available");
    }

    public static ReservationValidationResult conflict(Long id) {
        return new ReservationValidationResult(false, id, "venue time slot conflicts with another reservation");
    }

    public static ReservationValidationResult invalid(String message) {
        return new ReservationValidationResult(false, null, message);
    }

    public boolean isAvailable() { return available; }
    public Long getConflictingReservationId() { return conflictingReservationId; }
    public String getMessage() { return message; }
}
