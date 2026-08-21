package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.service.ActivityCheckInService;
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
@RequestMapping("activity/{activityId}/check-ins")
public class ActivityCheckInController {
    @Resource
    private ActivityCheckInService checkInService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult checkIn(@PathVariable("activityId") Long activityId,
                              @RequestParam("studentId") Long studentId,
                              @RequestParam("present") Boolean present) {
        try { return CommResult.ok(checkInService.checkIn(activityId, studentId, Boolean.TRUE.equals(present))); }
        catch (IllegalArgumentException ex) { return CommResult.error(ex.getMessage()); }
    }

    @GetMapping(value = "/credit-history", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult creditHistory(@PathVariable("activityId") Long activityId,
                                    @RequestParam("studentId") Long studentId) {
        return CommResult.ok(checkInService.creditHistory(studentId));
    }
}
