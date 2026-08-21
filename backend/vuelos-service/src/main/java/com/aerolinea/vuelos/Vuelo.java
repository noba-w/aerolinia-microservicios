package com.aerolinea.vuelos;

import java.time.LocalDate;

// record: clase inmutable de solo datos, genera constructor, getters (origen(), destino()...), equals, hashCode y toString automaticamente
public record Vuelo(Long id, String origen, String destino, LocalDate fecha) {
}
