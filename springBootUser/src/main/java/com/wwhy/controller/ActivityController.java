package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.entity.ActivityEntity;
import com.wwhy.service.ActivityService;
import com.wwhy.security.CurrentPrincipal;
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
@RequestMapping("activity")
public class ActivityController {
    @Resource
    private ActivityService activityService;
    @Resource
    private com.wwhy.service.RedisService redisService;

    @GetMapping(value = "/list", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult list(ActivityEntity condition) { return CommResult.ok(activityService.list(condition)); }

    @PostMapping(value = "", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult create(HttpServletRequest request, ActivityEntity activity) {
        CurrentPrincipal principal = new PrincipalResolver(redisService).resolve(request);
        if ((!principal.isStudent() && !principal.isTeacher()) || activity == null) return unauthorized();
        activity.setOrganizerId(principal.getId());
        try { return CommResult.ok(activityService.create(activity)); }
        catch (IllegalArgumentException ex) { return CommResult.error(ex.getMessage()); }
    }

    @PostMapping(value = "/{id}/approve", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult approve(HttpServletRequest request, @PathVariable("id") Long id) {
        CurrentPrincipal principal = new PrincipalResolver(redisService).resolve(request);
        if (!principal.isTeacher()) return unauthorized();
        return activityService.approve(id, principal.getId()) ? CommResult.ok() : CommResult.error("approval failed");
    }

    @PostMapping(value = "/{id}/reject", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult reject(HttpServletRequest request, @PathVariable("id") Long id,
                             @RequestParam(value = "comment", required = false) String comment) {
        CurrentPrincipal principal = new PrincipalResolver(redisService).resolve(request);
        if (!principal.isTeacher()) return unauthorized();
        return activityService.reject(id, principal.getId(), comment) ? CommResult.ok() : CommResult.error("rejection failed");
    }

    private CommResult unauthorized() { return CommResult.error(com.wwhy.common.Contant.RESULT_UNAUTHORIZED, com.wwhy.common.Contant.RESULT_UNAUTHORIZED_TEXT); }
}
