package ar.edu.utn.frba.ddsi.climalert.external.weather.impl;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.exceptions.climaException.ProveedorClimaException;
import ar.edu.utn.frba.ddsi.climalert.external.weather.WeatherProviderService;
import ar.edu.utn.frba.ddsi.climalert.external.weather.config.WeatherApiClientProperties;
import ar.edu.utn.frba.ddsi.climalert.external.weather.dto.WeatherApiResponse;
import ar.edu.utn.frba.ddsi.climalert.factories.MedicionClimaFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Implementacion de {@link WeatherProviderService} sobre WeatherAPI
 * (endpoint {@code /current.json}).
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherProviderServiceImpl implements WeatherProviderService {

    private static final String CURRENT_PATH = "/current.json";

    private final RestTemplate weatherApiRestTemplate;
    private final WeatherApiClientProperties properties;
    private final MedicionClimaFactory medicionClimaFactory;

    @Override
    public MedicionClima obtenerClimaActual() {
        String ubicacion = properties.getLocation();
        String url = UriComponentsBuilder
                .fromUriString(normalizarBaseUrl(properties.getBaseUrl()) + CURRENT_PATH)
                .queryParam("key", properties.getKey())
                .queryParam("q", ubicacion)
                .queryParam("aqi", "no")
                .toUriString();

        try {
            log.debug("Consultando WeatherAPI {} para '{}'", CURRENT_PATH, ubicacion);
            WeatherApiResponse respuesta = weatherApiRestTemplate.getForObject(url, WeatherApiResponse.class);

            if (respuesta == null || respuesta.current() == null) {
                throw new ProveedorClimaException(
                        "Respuesta vacia o invalida de WeatherAPI para '" + ubicacion + "'");
            }
            return medicionClimaFactory.desdeRespuesta(respuesta, ubicacion);
        } catch (RestClientException ex) {
            throw new ProveedorClimaException(
                    "Error al consultar WeatherAPI para '" + ubicacion + "'", ex);
        }
    }

    private String normalizarBaseUrl(String baseUrl) {
        if (baseUrl == null || baseUrl.isBlank()) {
            return "https://api.weatherapi.com/v1";
        }
        return baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
    }
}
