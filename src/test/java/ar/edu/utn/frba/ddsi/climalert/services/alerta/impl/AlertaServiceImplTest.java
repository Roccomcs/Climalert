package ar.edu.utn.frba.ddsi.climalert.services.alerta.impl;

import ar.edu.utn.frba.ddsi.climalert.config.AlertaProperties;
import ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta.Alerta;
import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.external.notificaciones.NotificacionesService;
import ar.edu.utn.frba.ddsi.climalert.factories.AlertaFactory;
import ar.edu.utn.frba.ddsi.climalert.repositories.AlertaRepository;
import ar.edu.utn.frba.ddsi.climalert.services.clima.ClimaService;
import ar.edu.utn.frba.ddsi.climalert.validators.AlertaValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AlertaServiceImplTest {

    private ClimaService climaService;
    private NotificacionesService notificacionesService;
    private AlertaRepository alertaRepository;
    private AlertaServiceImpl service;

    @BeforeEach
    void setUp() {
        climaService = mock(ClimaService.class);
        notificacionesService = mock(NotificacionesService.class);
        alertaRepository = mock(AlertaRepository.class);
        AlertaFactory alertaFactory = new AlertaFactory();
        AlertaValidator alertaValidator = new AlertaValidator(new AlertaProperties());
        service = new AlertaServiceImpl(
                climaService, notificacionesService, alertaRepository, alertaFactory, alertaValidator);
    }

    @Test
    void genera_y_notifica_cuando_temperatura_y_humedad_superan_los_umbrales() {
        MedicionClima critica = medicion(1L, 36.0, 65.0);
        when(climaService.obtenerUltima()).thenReturn(Optional.of(critica));
        when(alertaRepository.existePorMedicionId(anyLong())).thenReturn(false);
        when(notificacionesService.notificarAlerta(critica)).thenReturn(true);

        service.evaluarUltima();

        verify(notificacionesService, times(1)).notificarAlerta(critica);
        verify(alertaRepository, times(1)).save(any(Alerta.class));
    }

    @Test
    void no_notifica_cuando_solo_la_temperatura_es_alta() {
        MedicionClima medicion = medicion(2L, 40.0, 50.0);
        when(climaService.obtenerUltima()).thenReturn(Optional.of(medicion));

        service.evaluarUltima();

        verify(notificacionesService, never()).notificarAlerta(any());
        verify(alertaRepository, never()).save(any());
    }

    @Test
    void no_vuelve_a_notificar_si_la_medicion_ya_tiene_alerta() {
        MedicionClima critica = medicion(3L, 36.0, 65.0);
        when(climaService.obtenerUltima()).thenReturn(Optional.of(critica));
        when(alertaRepository.existePorMedicionId(3L)).thenReturn(true);

        service.evaluarUltima();

        verify(notificacionesService, never()).notificarAlerta(any());
        verify(alertaRepository, never()).save(any());
    }

    @Test
    void no_falla_cuando_no_hay_mediciones() {
        when(climaService.obtenerUltima()).thenReturn(Optional.empty());

        service.evaluarUltima();

        verify(notificacionesService, never()).notificarAlerta(any());
    }

    private MedicionClima medicion(Long id, double temp, double humedad) {
        return MedicionClima.builder()
                .id(id)
                .ubicacion("CABA")
                .temperaturaC(temp)
                .humedad(humedad)
                .condicion("Test")
                .vientoKph(10.0)
                .registradoEn(Instant.now())
                .build();
    }
}
