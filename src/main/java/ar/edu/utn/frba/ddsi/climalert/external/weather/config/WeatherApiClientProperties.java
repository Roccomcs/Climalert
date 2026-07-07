package ar.edu.utn.frba.ddsi.climalert.external.weather.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "weather.api")
public class WeatherApiClientProperties {
    private String baseUrl = "https://api.weatherapi.com/v1";
    private String key;
    private String location = "Buenos Aires";
}
