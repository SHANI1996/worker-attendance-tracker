package com.sos.worker.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class OvertimeEntry {

    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private Worker worker;

    @ManyToOne
    private AttendanceLog attendance;

    private Double hours;
    private Double amount;

    private String month;

    private String status; // PENDING / SETTLED
}