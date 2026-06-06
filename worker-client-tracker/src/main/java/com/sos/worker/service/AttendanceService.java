package com.sos.worker.service;

public interface AttendanceService {
    void clockIn(Long workerId, Long siteId);
    void clockOut(Long workerId);
}