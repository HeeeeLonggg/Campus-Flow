package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.entity.VenueReservationEntity;
import com.wwhy.service.VenueReservationService;
import com.wwhy.security.CurrentPrincipal;
import com.wwhy.security.PrincipalResolver;
import com.wwhy.vo.ReservationValidationResult;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@Controller
@ResponseBody
@RequestMapping("reservation")
public class VenueReservationController {
    @Resource
    private VenueReservationService reservationService;
    @Resource
    private com.wwhy.service.RedisService redisService;

    @PostMapping(value = "/validate", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult validate(VenueReservationEntity request) {
        ReservationValidationResult result = reservationService.validate(request);
        return CommResult.ok(result);
    }

    @PostMapping(value = "", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult create(HttpServletRequest servletRequest, VenueReservationEntity request) {
        CurrentPrincipal principal = new PrincipalResolver(redisService).resolve(servletRequest);
        if (!principal.isStudent() || (request != null && request.getOrganizerId() != null && !principal.getId().equals(request.getOrganizerId()))) return unauthorized();
        if (request != null) request.setOrganizerId(principal.getId());
        try { return CommResult.ok(reservationService.create(request)); }
        catch (IllegalArgumentException ex) { return CommResult.error(ex.getMessage()); }
    }

    private CommResult unauthorized() { return CommResult.error(com.wwhy.common.Contant.RESULT_UNAUTHORIZED, com.wwhy.common.Contant.RESULT_UNAUTHORIZED_TEXT); }

    @GetMapping(value = "/list", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult list(VenueReservationEntity condition) {
        return CommResult.ok(reservationService.list(condition));
    }
}
