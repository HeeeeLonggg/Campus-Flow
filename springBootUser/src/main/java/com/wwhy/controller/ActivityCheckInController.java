package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.service.ActivityCheckInService;
import com.wwhy.security.PrincipalResolver;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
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
@RequestMapping("activity/{activityId}/check-ins")
public class ActivityCheckInController {
    @Resource
    private ActivityCheckInService checkInService;
    @Resource
    private com.wwhy.service.RedisService redisService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult checkIn(HttpServletRequest request, @PathVariable("activityId") Long activityId,
                              @RequestParam("studentId") Long studentId,
                              @RequestParam("present") Boolean present) {
        if (!new PrincipalResolver(redisService).resolve(request).isTeacher()) return unauthorized();
        try { return CommResult.ok(checkInService.checkIn(activityId, studentId, Boolean.TRUE.equals(present))); }
        catch (IllegalArgumentException ex) { return CommResult.error(ex.getMessage()); }
    }

    @GetMapping(value = "/credit-history", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult creditHistory(HttpServletRequest request, @PathVariable("activityId") Long activityId,
                                    @RequestParam(value = "studentId", required = false) Long studentId) {
        com.wwhy.security.CurrentPrincipal principal = new PrincipalResolver(redisService).resolve(request);
        if (!principal.isStudent() || (studentId != null && !principal.getId().equals(studentId))) return unauthorized();
        return CommResult.ok(checkInService.creditHistory(principal.getId()));
    }

    private CommResult unauthorized() { return CommResult.error(com.wwhy.common.Contant.RESULT_UNAUTHORIZED, com.wwhy.common.Contant.RESULT_UNAUTHORIZED_TEXT); }
}
