package com.aerolinea.reservas;

// record: clase inmutable de solo datos, genera constructor, getters (id(), vueloId()...), equals, hashCode y toString automaticamente
public record Reserva(Long id, Long vueloId, String nombrePasajero) {
}
