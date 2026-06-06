package com.sos.worker.dto;

import lombok.*;

@Data
public class SiteRequest {
    private String siteName;
    private String location;
    private boolean active;
}