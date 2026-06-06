package com.sos.worker.service;

import com.sos.worker.entity.OvertimeEntry;
import com.sos.worker.repository.OvertimeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class OvertimeServiceImpl implements OvertimeService {

    private final OvertimeRepository repo;

    @Override
    public Map<String, Object> getMonthlySummary(Long workerId, String month) {

        List<OvertimeEntry> list =
                repo.findByWorkerIdAndMonth(workerId, month);

        double totalHours = 0;
        double totalAmount = 0;

        Map<String, Object> breakdown = new HashMap<>();

        for (OvertimeEntry e : list) {

            totalHours += e.getHours() == null ? 0 : e.getHours();
            totalAmount += e.getAmount() == null ? 0 : e.getAmount();

            String dateKey = e.getAttendance().getClockIn().toLocalDate().toString();

            breakdown.put(dateKey,
                    Map.of(
                            "hours", e.getHours(),
                            "amount", e.getAmount(),
                            "status", e.getStatus()
                    )
            );
        }

        Map<String, Object> res = new HashMap<>();
        res.put("workerId", workerId);
        res.put("month", month);
        res.put("totalOvertimeHours", totalHours);
        res.put("totalPayout", totalAmount);
        res.put("settlementStatus",
                list.stream().allMatch(x -> "SETTLED".equals(x.getStatus()))
                        ? "SETTLED"
                        : "PENDING"
        );
        res.put("dailyBreakdown", breakdown);

        return res;
    }

    @Override
    public String settleMonthly(Long workerId, String month) {

        List<OvertimeEntry> list =
                repo.findByWorkerIdAndMonth(workerId, month);

        for (OvertimeEntry e : list) {
            e.setStatus("SETTLED");
        }

        repo.saveAll(list);

        return "SETTLEMENT_DONE";
    }
}