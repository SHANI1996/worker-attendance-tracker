

package com.sos.worker.entity;

import com.sos.worker.enums.Designation;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;

    @Enumerated(EnumType.STRING)
    private Designation designation;

    private Double dailyWageRate;

    private boolean active;

	
}