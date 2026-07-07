package ar.edu.utn.frba.ddsi.climalert.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Umbrales que definen cuando una medicion se considera critica.
 * Prefijo: {@code climalert.alerta}.
 */
@Data
@ConfigurationProperties(prefix = "climalert.alerta")
public class AlertaProperties {

    /** Temperatura (°C) por encima de la cual se considera condicion critica. */
    private double umbralTemperatura = 35.0;

    /** Humedad (%) por encima de la cual se considera condicion critica. */
    private double umbralHumedad = 60.0;
}
