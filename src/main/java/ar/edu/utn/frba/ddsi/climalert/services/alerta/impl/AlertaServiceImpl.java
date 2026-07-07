package ar.edu.utn.frba.ddsi.climalert.services.alerta.impl;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta.Alerta;
import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.external.notificaciones.NotificacionesService;
import ar.edu.utn.frba.ddsi.climalert.factories.AlertaFactory;
import ar.edu.utn.frba.ddsi.climalert.repositories.AlertaRepository;
import ar.edu.utn.frba.ddsi.climalert.services.alerta.AlertaService;
import ar.edu.utn.frba.ddsi.climalert.services.clima.ClimaService;
import ar.edu.utn.frba.ddsi.climalert.validators.AlertaValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Analiza la ultima medicion disponible y, si se detectan condiciones criticas,
 * genera una alerta y dispara la notificacion correspondiente.
 *
 * <p>Para no notificar repetidamente mientras la condicion persiste, se genera
 * una unica alerta por medicion: si ya existe una alerta para la ultima
 * medicion, la evaluacion se saltea.</p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AlertaServiceImpl implements AlertaService {

    private final ClimaService climaService;
    private final NotificacionesService notificacionesService;
    private final AlertaRepository alertaRepository;
    private final AlertaFactory alertaFactory;
    private final AlertaValidator alertaValidator;

    @Override
    public void evaluarUltima() {
        Optional<MedicionClima> ultima = climaService.obtenerUltima();

        if (ultima.isEmpty()) {
            log.debug("No hay mediciones disponibles para evaluar todavia.");
            return;
        }

        MedicionClima medicion = ultima.get();

        if (!alertaValidator.esCritica(medicion)) {
            log.debug("Condiciones normales para la medicion {}.", medicion.getId());
            return;
        }

        if (alertaRepository.existePorMedicionId(medicion.getId())) {
            log.debug("La medicion {} ya tiene una alerta generada; se omite.", medicion.getId());
            return;
        }

        log.warn("Condicion critica detectada: ubicacion={}, temp={}C, humedad={}%",
                medicion.getUbicacion(), medicion.getTemperaturaC(), medicion.getHumedad());

        Alerta alerta = alertaFactory.crearDesde(medicion);
        if (notificacionesService.notificarAlerta(medicion)) {
            alerta.setNotificada(true);
        }
        alertaRepository.save(alerta);
    }

    @Override
    public List<Alerta> obtenerAlertas() {
        return alertaRepository.findAll();
    }
}
