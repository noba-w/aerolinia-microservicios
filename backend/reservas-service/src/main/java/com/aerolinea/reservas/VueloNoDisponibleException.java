package com.aerolinea.reservas;

public class VueloNoDisponibleException extends RuntimeException {

    public VueloNoDisponibleException(Long vueloId) {
        super("No existe un vuelo con id " + vueloId + ", no se puede crear la reserva");
    }

}
