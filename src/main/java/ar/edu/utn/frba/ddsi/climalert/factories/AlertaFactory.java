package ar.edu.utn.frba.ddsi.climalert.factories;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta.Alerta;
import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import org.springframework.stereotype.Component;

import java.time.Instant;

/**
 * Construye {@link Alerta} a partir de una medicion critica.
 */
@Component
public class AlertaFactory {

    public Alerta crearDesde(MedicionClima medicion) {
        return Alerta.builder()
                .medicion(medicion)
                .generadaEn(Instant.now())
                .notificada(false)
                .build();
    }
}
