package ar.edu.utn.frba.ddsi.climalert.services.clima.scheduler;

import ar.edu.utn.frba.ddsi.climalert.services.clima.ClimaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Dispara la obtencion y almacenamiento del clima cada 5 minutos.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ClimaRecoleccionScheduler {

    private final ClimaService climaService;

    /** Cada 5 minutos (300000 ms). */
    @Scheduled(fixedRateString = "${climalert.schedule.collection-rate-ms:300000}")
    public void recolectarClima() {
        try {
            climaService.recolectarYAlmacenar();
        } catch (Exception ex) {
            log.error("Fallo al recolectar el clima", ex);
        }
    }
}
