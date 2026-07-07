package ar.edu.utn.frba.ddsi.climalert.external.weather.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Mapeo (parcial) de la respuesta de WeatherAPI {@code /current.json}.
 * Solo se mapean los campos que Climalert necesita.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record WeatherApiResponse(
        Location location,
        Current current
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Location(
            String name,
            String region,
            String country,
            String localtime
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Current(
            @JsonProperty("temp_c") double tempC,
            double humidity,
            @JsonProperty("wind_kph") double windKph,
            @JsonProperty("last_updated") String lastUpdated,
            Condition condition
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Condition(
            String text
    ) {
    }
}
