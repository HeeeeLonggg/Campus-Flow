package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.service.ActivityRegistrationService;
import com.wwhy.security.CurrentPrincipal;
import com.wwhy.security.PrincipalResolver;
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
import javax.servlet.http.HttpServletRequest;

@Controller
@ResponseBody
@RequestMapping("activity/{activityId}/registrations")
public class ActivityRegistrationController {
    @Resource
    private ActivityRegistrationService registrationService;
    @Resource
    private com.wwhy.service.RedisService redisService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult register(HttpServletRequest request, @PathVariable("activityId") Long activityId,
                               @RequestParam(value = "studentId", required = false) Long studentId) {
        CurrentPrincipal principal = new PrincipalResolver(redisService).resolve(request);
        if (!principal.isStudent() || (studentId != null && !principal.getId().equals(studentId))) return unauthorized();
        return CommResult.ok(registrationService.register(activityId, principal.getId()));
    }

    @DeleteMapping(value = "/me", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult cancel(HttpServletRequest request, @PathVariable("activityId") Long activityId,
                             @RequestParam(value = "studentId", required = false) Long studentId) {
        CurrentPrincipal principal = new PrincipalResolver(redisService).resolve(request);
        if (!principal.isStudent() || (studentId != null && !principal.getId().equals(studentId))) return unauthorized();
        return registrationService.cancel(activityId, principal.getId()) ? CommResult.ok() : CommResult.error("registration cancellation failed");
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult list(@PathVariable("activityId") Long activityId) {
        return CommResult.ok(registrationService.list(activityId));
    }

    private CommResult unauthorized() { return CommResult.error(com.wwhy.common.Contant.RESULT_UNAUTHORIZED, com.wwhy.common.Contant.RESULT_UNAUTHORIZED_TEXT); }
}
