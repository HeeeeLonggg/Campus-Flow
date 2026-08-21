package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.entity.ActivityEntity;
import com.wwhy.service.ActivityService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;

@Controller
@ResponseBody
@RequestMapping("activity")
public class ActivityController {
    @Resource
    private ActivityService activityService;

    @GetMapping(value = "/list", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult list(ActivityEntity condition) { return CommResult.ok(activityService.list(condition)); }

    @PostMapping(value = "", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult create(ActivityEntity activity) {
        try { return CommResult.ok(activityService.create(activity)); }
        catch (IllegalArgumentException ex) { return CommResult.error(ex.getMessage()); }
    }

    @PostMapping(value = "/{id}/approve", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult approve(@PathVariable("id") Long id, @RequestParam("operatorId") Long operatorId) {
        return activityService.approve(id, operatorId) ? CommResult.ok() : CommResult.error("approval failed");
    }

    @PostMapping(value = "/{id}/reject", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult reject(@PathVariable("id") Long id, @RequestParam("operatorId") Long operatorId,
                             @RequestParam(value = "comment", required = false) String comment) {
        return activityService.reject(id, operatorId, comment) ? CommResult.ok() : CommResult.error("rejection failed");
    }
}
