package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.service.AnalyticsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import javax.annotation.Resource;
import java.util.Calendar;
import java.util.Date;

@Controller
@ResponseBody
@RequestMapping("analytics")
public class AnalyticsController {
    @Resource
    private AnalyticsService analyticsService;

    @GetMapping(value = "/venue-utilization", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult venueUtilization(
            @RequestParam(value = "startTime", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @RequestParam(value = "endTime", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime) {
        Date now = new Date();
        if (endTime == null) endTime = now;
        if (startTime == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(endTime);
            calendar.add(Calendar.DAY_OF_MONTH, -30);
            startTime = calendar.getTime();
        }
        return CommResult.ok(analyticsService.getVenueUtilization(startTime, endTime));
    }

    @GetMapping(value = "/registration-conversion", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult registrationConversion(
            @RequestParam(value = "startTime", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @RequestParam(value = "endTime", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime) {
        Date[] range = normalizeRange(startTime, endTime);
        return CommResult.ok(analyticsService.getRegistrationConversion(range[0], range[1]));
    }

    @GetMapping(value = "/no-show-rate", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult noShowRate(
            @RequestParam(value = "startTime", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @RequestParam(value = "endTime", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime) {
        Date[] range = normalizeRange(startTime, endTime);
        return CommResult.ok(analyticsService.getNoShowRate(range[0], range[1]));
    }

    private Date[] normalizeRange(Date startTime, Date endTime) {
        Date normalizedEnd = endTime == null ? new Date() : endTime;
        Date normalizedStart = startTime;
        if (normalizedStart == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(normalizedEnd);
            calendar.add(Calendar.DAY_OF_MONTH, -30);
            normalizedStart = calendar.getTime();
        }
        return new Date[]{normalizedStart, normalizedEnd};
    }
}
