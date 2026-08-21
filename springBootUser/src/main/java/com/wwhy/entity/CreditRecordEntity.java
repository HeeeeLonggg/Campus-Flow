package com.wwhy.entity;

import com.wwhy.common.entity.BasicEntity;
import java.util.Date;

public class CreditRecordEntity extends BasicEntity {
    private static final long serialVersionUID = 1L;
    private Long activityId;
    private Long studentId;
    private Integer points;
    private String reason;
    private Date createdAt;

    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
