package com.sos.worker.controller;

import com.sos.worker.entity.AttendanceLog;
import com.sos.worker.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceQueryController {

    private final AttendanceRepository repo;
    
    

    @GetMapping("/log")
    public Page<AttendanceLog> get(
            @RequestParam Long workerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return repo.findByWorkerId(workerId, PageRequest.of(page, size));
    }
}