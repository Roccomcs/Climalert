package ar.edu.utn.frba.ddsi.climalert.services.alerta.scheduler;

import ar.edu.utn.frba.ddsi.climalert.services.alerta.AlertaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Dispara el analisis de la ultima medicion climatica cada 1 minuto.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AlertaProcesamientoScheduler {

    private final AlertaService alertaService;

    /** Cada 1 minuto (60000 ms). */
    @Scheduled(fixedRateString = "${climalert.schedule.evaluation-rate-ms:60000}")
    public void procesarAlertas() {
        try {
            alertaService.evaluarUltima();
        } catch (Exception ex) {
            log.error("Fallo al procesar alertas", ex);
        }
    }
}
