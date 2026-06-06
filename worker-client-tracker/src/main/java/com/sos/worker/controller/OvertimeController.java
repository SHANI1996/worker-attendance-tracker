package com.sos.worker.controller;

import com.sos.worker.service.OvertimeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/overtime")
@RequiredArgsConstructor
public class OvertimeController {

    private final OvertimeService service;

    @GetMapping("/summary/{workerId}")
    public Map<String, Object> summary(
            @PathVariable Long workerId,
            @RequestParam String month
    ) {
        return service.getMonthlySummary(workerId, month);
    }

    @PostMapping("/settle/{workerId}")
    public String settle(
            @PathVariable Long workerId,
            @RequestParam String month
    ) {
        return service.settleMonthly(workerId, month);
    }
}