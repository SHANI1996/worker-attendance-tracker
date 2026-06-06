package com.sos.worker.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
public class AttendanceLog {

    @Id @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Worker worker;

    @ManyToOne(fetch = FetchType.LAZY)
    private Site site;

    private LocalDateTime clockIn;
    private LocalDateTime clockOut;

    private Double totalHours;
    private Double overtimeHours;

    private boolean flagged;

	
}