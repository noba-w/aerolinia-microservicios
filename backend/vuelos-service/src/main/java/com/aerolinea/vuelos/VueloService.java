package com.aerolinea.vuelos;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// @Service: marca esta clase como un bean gestionado por Spring (lógica de negocio),
// para que el controlador pueda pedirle una instancia sin crearla con "new" (inyección de dependencias)
@Service
public class VueloService {

    private final Map<Long, Vuelo> vuelos = new ConcurrentHashMap<>();
    private final AtomicLong contadorId = new AtomicLong();

    public VueloService() {
        crear(new Vuelo(null, "Madrid", "Barcelona", LocalDate.of(2026, 9, 1)));
        crear(new Vuelo(null, "Madrid", "Paris", LocalDate.of(2026, 9, 3)));
        crear(new Vuelo(null, "Barcelona", "Roma", LocalDate.of(2026, 9, 5)));
    }

    public List<Vuelo> listarVuelos() {
        return List.copyOf(vuelos.values());
    }

    public Vuelo obtenerPorId(Long id) {
        Vuelo vuelo = vuelos.get(id);
        if (vuelo == null) {
            throw new VueloNoEncontradoException(id);
        }
        return vuelo;
    }

    public Vuelo crear(Vuelo vuelo) {
        long id = contadorId.incrementAndGet();
        Vuelo nuevoVuelo = new Vuelo(id, vuelo.origen(), vuelo.destino(), vuelo.fecha());
        vuelos.put(id, nuevoVuelo);
        return nuevoVuelo;
    }

    public Vuelo actualizar(Long id, Vuelo vuelo) {
        if (!vuelos.containsKey(id)) {
            throw new VueloNoEncontradoException(id);
        }
        Vuelo vueloActualizado = new Vuelo(id, vuelo.origen(), vuelo.destino(), vuelo.fecha());
        vuelos.put(id, vueloActualizado);
        return vueloActualizado;
    }

    public void eliminar(Long id) {
        if (!vuelos.containsKey(id)) {
            throw new VueloNoEncontradoException(id);
        }
        vuelos.remove(id);
    }

}
