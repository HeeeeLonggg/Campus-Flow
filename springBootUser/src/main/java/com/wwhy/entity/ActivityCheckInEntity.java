package com.wwhy.entity;

import com.wwhy.common.entity.BasicEntity;
import java.util.Date;

public class ActivityCheckInEntity extends BasicEntity {
    private static final long serialVersionUID = 1L;
    public static final String STATUS_PRESENT = "PRESENT";
    public static final String STATUS_NO_SHOW = "NO_SHOW";
    private Long activityId;
    private Long studentId;
    private String status;
    private Date checkedInAt;

    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getCheckedInAt() { return checkedInAt; }
    public void setCheckedInAt(Date checkedInAt) { this.checkedInAt = checkedInAt; }
}
