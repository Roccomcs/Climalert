package ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

/**
 * Alerta generada a partir de una medición climática crítica.
 * Se persiste para dejar registro y evitar notificar dos veces la misma medición.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alerta {

    private Long id;
    private MedicionClima medicion;
    private Instant generadaEn;
    private boolean notificada;
}
