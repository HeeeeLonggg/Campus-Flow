package com.wwhy.controller;

import com.wwhy.common.result.CommResult;
import com.wwhy.entity.VenueEntity;
import com.wwhy.service.VenueService;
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

@Controller
@ResponseBody
@RequestMapping("venue")
public class VenueController {

    @Resource
    private VenueService venueService;

    @GetMapping(value = "/list", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult list(VenueEntity condition) {
        return CommResult.ok(venueService.list(condition));
    }

    @PostMapping(value = "/save", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult save(VenueEntity venue) {
        try {
            return CommResult.ok(venueService.save(venue));
        } catch (IllegalArgumentException ex) {
            return CommResult.error(ex.getMessage());
        }
    }

    @PutMapping(value = "/{id}/status", produces = MediaType.APPLICATION_JSON_UTF8_VALUE)
    public CommResult updateStatus(@PathVariable("id") Long id,
                                   @RequestParam("status") Byte status) {
        return venueService.updateStatus(id, status)
                ? CommResult.ok()
                : CommResult.error("venue status update failed");
    }
}
