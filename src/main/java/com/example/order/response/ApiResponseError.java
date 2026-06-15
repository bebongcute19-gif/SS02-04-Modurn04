package com.example.order.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ApiResponseError {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
}
