package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.service.ActivityRegistrationService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;

@Controller
@ResponseBody
@RequestMapping("activity/{activityId}/registrations")
public class ActivityRegistrationController {
    @Resource
    private ActivityRegistrationService registrationService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult register(@PathVariable("activityId") Long activityId, @RequestParam("studentId") Long studentId) {
        return CommResult.ok(registrationService.register(activityId, studentId));
    }

    @DeleteMapping(value = "/me", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult cancel(@PathVariable("activityId") Long activityId, @RequestParam("studentId") Long studentId) {
        return registrationService.cancel(activityId, studentId) ? CommResult.ok() : CommResult.error("registration cancellation failed");
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult list(@PathVariable("activityId") Long activityId) {
        return CommResult.ok(registrationService.list(activityId));
    }
}
