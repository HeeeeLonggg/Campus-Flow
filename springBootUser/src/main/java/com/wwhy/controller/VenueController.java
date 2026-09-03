package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.entity.VenueEntity;
import com.wwhy.service.VenueService;
import com.wwhy.security.CurrentPrincipal;
import com.wwhy.security.PrincipalResolver;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@Controller
@ResponseBody
@RequestMapping("venue")
public class VenueController {

    @Resource
    private VenueService venueService;
    @Resource
    private com.wwhy.service.RedisService redisService;

    @GetMapping(value = "/list", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult list(VenueEntity condition) {
        return CommResult.ok(venueService.list(condition));
    }

    @PostMapping(value = "/save", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult save(HttpServletRequest request, VenueEntity venue) {
        if (!new PrincipalResolver(redisService).resolve(request).isTeacher()) return unauthorized();
        try {
            return CommResult.ok(venueService.save(venue));
        } catch (IllegalArgumentException ex) {
            return CommResult.error(ex.getMessage());
        }
    }

    @PutMapping(value = "/{id}/status", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult updateStatus(HttpServletRequest request, @PathVariable("id") Long id,
                                   @RequestParam("status") Byte status) {
        if (!new PrincipalResolver(redisService).resolve(request).isTeacher()) return unauthorized();
        return venueService.updateStatus(id, status)
                ? CommResult.ok()
                : CommResult.error("venue status update failed");
    }

    private CommResult unauthorized() { return CommResult.error(com.wwhy.common.Contant.RESULT_UNAUTHORIZED, com.wwhy.common.Contant.RESULT_UNAUTHORIZED_TEXT); }
}
