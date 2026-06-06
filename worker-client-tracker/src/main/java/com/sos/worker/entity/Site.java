package com.sos.worker.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Site {

    @Id @GeneratedValue
    private Long id;

    private String siteName;
    private String location;
    private boolean active;
	
}