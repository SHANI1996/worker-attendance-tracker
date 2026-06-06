package com.sos.worker.service;

import java.util.Map;

public interface OvertimeService {

    Map<String, Object> getMonthlySummary(Long workerId, String month);

    String settleMonthly(Long workerId, String month);
}