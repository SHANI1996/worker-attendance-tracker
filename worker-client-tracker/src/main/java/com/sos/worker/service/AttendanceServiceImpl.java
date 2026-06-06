package com.sos.worker.service;

import com.sos.worker.entity.*;
import com.sos.worker.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final WorkerRepository workerRepo;
    private final SiteRepository siteRepo;
    private final AttendanceRepository attendanceRepo;
    private final RedisTemplate<String, Object> redis;

    // =========================
    // CLOCK IN
    // =========================
    @Override
    public void clockIn(Long workerId, Long siteId) {

        Worker worker = workerRepo.findById(workerId)
                .orElseThrow(() -> new RuntimeException("WORKER_NOT_FOUND"));

        Site site = siteRepo.findById(siteId)
                .orElseThrow(() -> new RuntimeException("SITE_NOT_FOUND"));

        String key = buildKey(workerId);

        if (Boolean.TRUE.equals(redis.hasKey(key))) {
            throw new RuntimeException("DUPLICATE_CLOCK_IN");
        }

        // Store structured data
        redis.opsForHash().put(key, "workerId", workerId.toString());
        redis.opsForHash().put(key, "siteId", siteId.toString());
        redis.opsForHash().put(key, "clockIn", LocalDateTime.now().toString());
    }

    // =========================
    // CLOCK OUT
    // =========================
    @Override
    public void clockOut(Long workerId) {

        String key = buildKey(workerId);

        Object clockInObj = redis.opsForHash().get(key, "clockIn");
        Object siteIdObj = redis.opsForHash().get(key, "siteId");

        if (clockInObj == null || siteIdObj == null) {
            throw new RuntimeException("NOT_CLOCKED_IN");
        }

        LocalDateTime clockIn = LocalDateTime.parse(clockInObj.toString());
        Long siteId = Long.parseLong(siteIdObj.toString());

        Worker worker = workerRepo.findById(workerId)
                .orElseThrow(() -> new RuntimeException("WORKER_NOT_FOUND"));

        Site site = siteRepo.findById(siteId)
                .orElseThrow(() -> new RuntimeException("SITE_NOT_FOUND"));

        LocalDateTime clockOut = LocalDateTime.now();

        double hours = Duration.between(clockIn, clockOut).toMinutes() / 60.0;

        AttendanceLog log = new AttendanceLog();
        log.setWorker(worker);
        log.setSite(site);
        log.setClockIn(clockIn);
        log.setClockOut(clockOut);
        log.setTotalHours(hours);
        log.setOvertimeHours(Math.max(0, hours - 8));
        log.setFlagged(hours > 10);

        attendanceRepo.save(log);

        // cleanup
        redis.delete(key);
    }

    private String buildKey(Long workerId) {
        return "ACTIVE:WORKER:" + workerId;
    }
}