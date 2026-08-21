package com.wwhy.entity;

import com.wwhy.common.entity.BasicEntity;

import java.util.Date;

/** A reservable campus venue. */
public class VenueEntity extends BasicEntity {

    private static final long serialVersionUID = 1L;

    public static final Byte STATUS_DISABLED = 0;
    public static final Byte STATUS_ACTIVE = 1;

    private String name;
    private String location;
    private Integer capacity;
    private String facilities;
    private String openTime;
    private String closeTime;
    private Byte status;
    private Date createdAt;
    private Date updatedAt;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public String getFacilities() { return facilities; }
    public void setFacilities(String facilities) { this.facilities = facilities; }
    public String getOpenTime() { return openTime; }
    public void setOpenTime(String openTime) { this.openTime = openTime; }
    public String getCloseTime() { return closeTime; }
    public void setCloseTime(String closeTime) { this.closeTime = closeTime; }
    public Byte getStatus() { return status; }
    public void setStatus(Byte status) { this.status = status; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
}
