package com.sos.worker.repository;

import com.sos.worker.entity.AttendanceLog;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface AttendanceRepository extends JpaRepository<AttendanceLog, Long> {

    @Query("""
        SELECT a FROM AttendanceLog a
        JOIN FETCH a.worker
        JOIN FETCH a.site
        WHERE a.worker.id = :workerId
    """)
    Page<AttendanceLog> findByWorkerId(@Param("workerId") Long workerId, Pageable pageable);
}