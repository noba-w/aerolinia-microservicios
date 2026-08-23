package com.aerolinea.vuelos;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vuelos")
public class VueloController {

    // Spring inyecta automáticamente el bean @Service que creamos, gracias al constructor
    private final VueloService vueloService;

    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @GetMapping
    public List<Vuelo> listarVuelos() {
        return vueloService.listarVuelos();
    }

    @GetMapping("/{id}")
    public Vuelo obtenerVuelo(@PathVariable Long id) {
        return vueloService.obtenerPorId(id);
    }

    @PostMapping
    public Vuelo crearVuelo(@RequestBody Vuelo vuelo) {
        return vueloService.crear(vuelo);
    }

    @PutMapping("/{id}")
    public Vuelo actualizarVuelo(@PathVariable Long id, @RequestBody Vuelo vuelo) {
        return vueloService.actualizar(id, vuelo);
    }

    @DeleteMapping("/{id}")
    public void eliminarVuelo(@PathVariable Long id) {
        vueloService.eliminar(id);
    }

}
