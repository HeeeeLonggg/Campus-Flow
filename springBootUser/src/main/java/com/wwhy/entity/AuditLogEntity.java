package com.wwhy.entity;

import com.wwhy.common.entity.BasicEntity;

import java.util.Date;

public class AuditLogEntity extends BasicEntity {
    private static final long serialVersionUID = 1L;
    private Long activityId;
    private Long operatorId;
    private String action;
    private String comment;
    private Date createdAt;

    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public Long getOperatorId() { return operatorId; }
    public void setOperatorId(Long operatorId) { this.operatorId = operatorId; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}
