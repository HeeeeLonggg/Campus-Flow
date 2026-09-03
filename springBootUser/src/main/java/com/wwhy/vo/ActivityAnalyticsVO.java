package com.wwhy.vo;

public class ActivityAnalyticsVO {
    private Long activityId;
    private String activityTitle;
    private Integer capacity;
    private Long registeredCount;
    private Long noShowCount;
    private Double rate;

    public ActivityAnalyticsVO() { }
    public ActivityAnalyticsVO(Long activityId, String activityTitle, Integer capacity, Long registeredCount, Long noShowCount) {
        this.activityId = activityId;
        this.activityTitle = activityTitle;
        this.capacity = capacity;
        this.registeredCount = registeredCount;
        this.noShowCount = noShowCount;
    }
    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public String getActivityTitle() { return activityTitle; }
    public void setActivityTitle(String activityTitle) { this.activityTitle = activityTitle; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Long getRegisteredCount() { return registeredCount; }
    public void setRegisteredCount(Long registeredCount) { this.registeredCount = registeredCount; }
    public Long getNoShowCount() { return noShowCount; }
    public void setNoShowCount(Long noShowCount) { this.noShowCount = noShowCount; }
    public Double getRate() { return rate; }
    public void setRate(Double rate) { this.rate = rate; }
}
