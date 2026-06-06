package com.sos.worker.repository;

import com.sos.worker.entity.OvertimeEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OvertimeRepository extends JpaRepository<OvertimeEntry, Long> {

    List<OvertimeEntry> findByWorkerIdAndMonth(Long workerId, String month);
}