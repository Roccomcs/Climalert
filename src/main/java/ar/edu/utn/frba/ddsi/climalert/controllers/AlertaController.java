package ar.edu.utn.frba.ddsi.climalert.controllers;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta.Alerta;
import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.dto.alerta.AlertaResponse;
import ar.edu.utn.frba.ddsi.climalert.dto.clima.MedicionClimaResponse;
import ar.edu.utn.frba.ddsi.climalert.services.alerta.AlertaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/alertas")
public class AlertaController {

    private final AlertaService alertaService;

    public AlertaController(AlertaService alertaService) {
        this.alertaService = alertaService;
    }

    // GET /alertas - Registro de alertas generadas
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<AlertaResponse> obtenerAlertas() {
        return alertaService.obtenerAlertas().stream()
                .map(this::toResponse)
                .toList();
    }

    private AlertaResponse toResponse(Alerta a) {
        return new AlertaResponse(
                a.getId(),
                toMedicionResponse(a.getMedicion()),
                a.getGeneradaEn(),
                a.isNotificada()
        );
    }

    private MedicionClimaResponse toMedicionResponse(MedicionClima m) {
        if (m == null) {
            return null;
        }
        return new MedicionClimaResponse(
                m.getId(),
                m.getUbicacion(),
                m.getTemperaturaC(),
                m.getHumedad(),
                m.getCondicion(),
                m.getVientoKph(),
                m.getRegistradoEn()
        );
    }
}
