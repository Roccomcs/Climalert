package ar.edu.utn.frba.ddsi.climalert.factories;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.external.weather.dto.WeatherApiResponse;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Construye {@link MedicionClima} a partir de la respuesta cruda de WeatherAPI.
 */
@Component
public class MedicionClimaFactory {

    public MedicionClima desdeRespuesta(WeatherApiResponse respuesta, String ubicacionConsultada) {
        WeatherApiResponse.Current current = respuesta.current();
        String ubicacion = respuesta.location() != null
                ? respuesta.location().name()
                : ubicacionConsultada;

        return MedicionClima.builder()
                .ubicacion(ubicacion)
                .temperaturaC(current.tempC())
                .humedad(current.humidity())
                .condicion(current.condition() != null ? current.condition().text() : null)
                .vientoKph(current.windKph())
                .registradoEn(Instant.now())
                .build();
    }
}
