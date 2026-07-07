package ar.edu.utn.frba.ddsi.climalert.domain.entities.clima;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

/**
 * Registro de una medición climática obtenida del proveedor externo.
 * Se almacena para registro histórico y análisis posterior.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicionClima {

    private Long id;
    private String ubicacion;
    private double temperaturaC;
    private double humedad;
    private String condicion;
    private double vientoKph;
    private Instant registradoEn;
}
