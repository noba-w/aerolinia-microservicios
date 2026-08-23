package com.aerolinea.reservas;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

// @Configuration: le dice a Spring que esta clase define beans manualmente,
// para casos como RestTemplate que no traen su propia anotacion @Component
@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
