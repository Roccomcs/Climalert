package ar.edu.utn.frba.ddsi.climalert.external.weather.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class WeatherApiClientConfig {

    @Bean
    public RestTemplate weatherApiRestTemplate() {
        return new RestTemplate();
    }
}
