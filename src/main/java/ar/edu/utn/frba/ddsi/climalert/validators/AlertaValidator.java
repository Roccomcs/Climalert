package ar.edu.utn.frba.ddsi.climalert.validators;

import ar.edu.utn.frba.ddsi.climalert.config.AlertaProperties;
import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Determina si una medicion representa una condicion climatica peligrosa.
 *
 * <p>Condicion critica (primera iteracion): temperatura mayor al umbral
 * <b>y</b> humedad mayor al umbral.</p>
 */
@Component
@RequiredArgsConstructor
public class AlertaValidator {

    private final AlertaProperties properties;

    public boolean esCritica(MedicionClima medicion) {
        return medicion.getTemperaturaC() > properties.getUmbralTemperatura()
                && medicion.getHumedad() > properties.getUmbralHumedad();
    }
}
