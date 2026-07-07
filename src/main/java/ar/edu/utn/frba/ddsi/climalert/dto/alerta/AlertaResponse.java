package ar.edu.utn.frba.ddsi.climalert.dto.alerta;

import ar.edu.utn.frba.ddsi.climalert.dto.clima.MedicionClimaResponse;

import java.time.Instant;

public record AlertaResponse(
        Long id,
        MedicionClimaResponse medicion,
        Instant generadaEn,
        boolean notificada
) {}
