package com.dbizz.taskmanager.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        String error,
        String message,
        Integer status
) {
}
