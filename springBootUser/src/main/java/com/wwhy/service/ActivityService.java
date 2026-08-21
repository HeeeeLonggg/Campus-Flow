package com.wwhy.service;

import com.wwhy.entity.ActivityEntity;

import java.util.List;

public interface ActivityService {
    ActivityEntity create(ActivityEntity activity);
    boolean approve(Long id, Long operatorId);
    boolean reject(Long id, Long operatorId, String comment);
    List<ActivityEntity> list(ActivityEntity condition);
}
