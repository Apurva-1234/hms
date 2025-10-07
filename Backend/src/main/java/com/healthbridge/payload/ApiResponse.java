package com.learning.emp_mgm.payload;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ApiResponse {

    private String status;
    private String message;
    private LocalDateTime timestamp;

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(String status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}