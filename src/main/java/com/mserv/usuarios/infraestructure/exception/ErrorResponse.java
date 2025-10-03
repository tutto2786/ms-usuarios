package com.mserv.usuarios.infraestructure.exception;

import lombok.*;


import java.time.Instant;
import java.util.Map;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ErrorResponse {
    private Instant timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private Map<String, String> validationErrors;
}
