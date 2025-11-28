package org.example.webapp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DemoDTO {
    private String status;
    private String message;
    private String error;
    private String ip =  "127.0.0.1";
}
