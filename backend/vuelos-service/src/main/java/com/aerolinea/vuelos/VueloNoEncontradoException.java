package com.aerolinea.vuelos;

public class VueloNoEncontradoException extends RuntimeException {

    public VueloNoEncontradoException(Long id) {
        super("No existe un vuelo con id " + id);
    }

}
