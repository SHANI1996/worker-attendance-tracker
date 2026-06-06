package com.sos.worker.controller;

import com.sos.worker.dto.*;
import com.sos.worker.entity.AttendanceLog;
import com.sos.worker.service.AttendanceService;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService service;
    private final RedisTemplate<String, Object> redisTemplate;

    @PostMapping("/clock-in")
    public String in(@RequestBody ClockInRequest req) {
        service.clockIn(req.getWorkerId(), req.getSiteId());
        return "OK";
    }

    @PostMapping("/clock-out")
    public String out(@RequestBody ClockOutRequest req) {
        service.clockOut(req.getWorkerId());
        return "OK";
    }

    @GetMapping("/active")
    public Map<String, Object> getActiveWorkers() {

        Map<String, Object> response = new HashMap<>();

        Set<String> keys = redisTemplate.keys("ACTIVE:*");

        if (keys == null || keys.isEmpty()) {
            response.put("message", "No active workers");
            return response;
        }

        List<Map<String, Object>> list = new ArrayList<>();

        for (String key : keys) {
            Object siteId = redisTemplate.opsForValue().get(key);
            String workerId = key.replace("ACTIVE:", "");

            Map<String, Object> obj = new HashMap<>();
            obj.put("workerId", workerId);
            obj.put("siteId", siteId);
            obj.put("status", "CLOCKED_IN");

            list.add(obj);
        }

        response.put("count", list.size());
        response.put("data", list);

        return response;
    }
    
    
}