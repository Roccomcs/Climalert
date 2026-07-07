package ar.edu.utn.frba.ddsi.climalert.dto.clima;

import java.time.Instant;

public record MedicionClimaResponse(
        Long id,
        String ubicacion,
        double temperaturaC,
        double humedad,
        String condicion,
        double vientoKph,
        Instant registradoEn
) {}
