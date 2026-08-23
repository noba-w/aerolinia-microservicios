package com.aerolinea.vuelos;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class VueloServiceTest {

    @Test
    void listarVuelosDevuelveLosTresVuelosIniciales() {
        VueloService service = new VueloService();

        var vuelos = service.listarVuelos();

        assertEquals(3, vuelos.size());
    }

    @Test
    void crearAsignaUnIdAutomaticamente() {
        VueloService service = new VueloService();

        Vuelo nuevoVuelo = new Vuelo(null, "Valencia", "Sevilla", LocalDate.of(2026, 10, 1));
        Vuelo vueloCreado = service.crear(nuevoVuelo);

        assertNotNull(vueloCreado.id());
        assertEquals("Valencia", vueloCreado.origen());
    }

    @Test
    void crearAumentaElNumeroDeVuelosListados() {
        VueloService service = new VueloService();

        service.crear(new Vuelo(null, "Bilbao", "Lisboa", LocalDate.of(2026, 10, 5)));

        assertEquals(4, service.listarVuelos().size());
    }

}
