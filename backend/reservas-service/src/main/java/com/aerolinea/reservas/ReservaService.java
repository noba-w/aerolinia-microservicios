package com.aerolinea.reservas;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ReservaService {

    private final Map<Long, Reserva> reservas = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong();
    private final VueloClient vueloClient;

    public ReservaService(VueloClient vueloClient) {
        this.vueloClient = vueloClient;
    }

    public Reserva crear(Reserva reserva) {
        if (!vueloClient.existeVuelo(reserva.vueloId())) {
            throw new VueloNoDisponibleException(reserva.vueloId());
        }
        long id = contadorId.incrementAndGet();
        Reserva nuevaReserva = new Reserva(id, reserva.vueloId(), reserva.nombrePasajero());
        reservas.put(id, nuevaReserva);
        return nuevaReserva;
    }

}
