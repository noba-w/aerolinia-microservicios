package com.aerolinea.vuelos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/vuelos")
public class VueloController {

    @GetMapping
    public List<Vuelo> listarVuelos() {
        return List.of(
                new Vuelo(1L, "Madrid", "Barcelona", LocalDate.of(2026, 9, 1)),
                new Vuelo(2L, "Madrid", "Paris", LocalDate.of(2026, 9, 3)),
                new Vuelo(3L, "Barcelona", "Roma", LocalDate.of(2026, 9, 5))
        );
    }

}
