package ar.edu.utn.frba.ddsi.climalert.controllers;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.dto.clima.MedicionClimaResponse;
import ar.edu.utn.frba.ddsi.climalert.exceptions.climaException.MedicionNoEncontradaException;
import ar.edu.utn.frba.ddsi.climalert.services.clima.ClimaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clima")
public class ClimaController {

    private final ClimaService climaService;

    public ClimaController(ClimaService climaService) {
        this.climaService = climaService;
    }

    // GET /clima - Registro historico de mediciones
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<MedicionClimaResponse> obtenerHistorico() {
        return climaService.obtenerHistorico().stream()
                .map(this::toResponse)
                .toList();
    }

    // GET /clima/actual - Ultima medicion disponible
    @GetMapping("/actual")
    @ResponseStatus(HttpStatus.OK)
    public MedicionClimaResponse obtenerActual() {
        return climaService.obtenerUltima()
                .map(this::toResponse)
                .orElseThrow(() -> new MedicionNoEncontradaException("Todavia no hay mediciones registradas"));
    }

    private MedicionClimaResponse toResponse(MedicionClima m) {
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
