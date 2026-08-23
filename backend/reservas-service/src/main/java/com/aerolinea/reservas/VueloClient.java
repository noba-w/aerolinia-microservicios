package com.aerolinea.reservas;

import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

// @Component: bean generico de Spring (no encaja como @Service ni @RestController);
// esta clase representa la comunicacion saliente hacia otro microservicio (vuelos-service)
@Component
public class VueloClient {

    private static final String VUELOS_SERVICE_URL = "http://localhost:8081/api/vuelos";

    private final RestTemplate restTemplate;

    public VueloClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean existeVuelo(Long vueloId) {
        try {
            restTemplate.getForObject(VUELOS_SERVICE_URL + "/" + vueloId, Object.class);
            return true;
        } catch (HttpClientErrorException.NotFound ex) {
            return false;
        }
    }

}
