package com.wwhy.vo;

public class VenueUtilizationVO {
    private Long venueId;
    private String venueName;
    private Long reservedMinutes;
    private Double utilizationRate;

    public Long getVenueId() { return venueId; }
    public void setVenueId(Long venueId) { this.venueId = venueId; }
    public String getVenueName() { return venueName; }
    public void setVenueName(String venueName) { this.venueName = venueName; }
    public Long getReservedMinutes() { return reservedMinutes; }
    public void setReservedMinutes(Long reservedMinutes) { this.reservedMinutes = reservedMinutes; }
    public Double getUtilizationRate() { return utilizationRate; }
    public void setUtilizationRate(Double utilizationRate) { this.utilizationRate = utilizationRate; }
}
