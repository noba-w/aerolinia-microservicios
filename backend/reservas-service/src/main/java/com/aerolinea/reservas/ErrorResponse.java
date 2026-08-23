package com.aerolinea.reservas;

import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime timestamp, int status, String mensaje) {
}
