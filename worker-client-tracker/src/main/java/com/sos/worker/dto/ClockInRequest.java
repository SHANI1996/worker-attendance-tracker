package com.sos.worker.dto;

import lombok.*;

@Data
public class ClockInRequest {
    private Long workerId;
    private Long siteId;
	
}