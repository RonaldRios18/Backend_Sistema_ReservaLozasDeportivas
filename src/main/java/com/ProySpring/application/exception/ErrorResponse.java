package com.ProySpring.application.exception;

import java.time.LocalDateTime;

public record ErrorResponse(String mensaje, LocalDateTime fecha) {}
