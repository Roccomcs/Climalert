package ar.edu.utn.frba.ddsi.climalert.services.clima.impl;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.external.weather.WeatherProviderService;
import ar.edu.utn.frba.ddsi.climalert.repositories.MedicionClimaRepository;
import ar.edu.utn.frba.ddsi.climalert.services.clima.ClimaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClimaServiceImpl implements ClimaService {

    private final WeatherProviderService weatherProviderService;
    private final MedicionClimaRepository medicionClimaRepository;

    @Override
    public MedicionClima recolectarYAlmacenar() {
        MedicionClima medicion = weatherProviderService.obtenerClimaActual();
        MedicionClima guardada = medicionClimaRepository.save(medicion);
        log.info("Medicion climatica almacenada: id={}, ubicacion={}, temp={}C, humedad={}%",
                guardada.getId(), guardada.getUbicacion(),
                guardada.getTemperaturaC(), guardada.getHumedad());
        return guardada;
    }

    @Override
    public List<MedicionClima> obtenerHistorico() {
        return medicionClimaRepository.findAll();
    }

    @Override
    public Optional<MedicionClima> obtenerUltima() {
        return medicionClimaRepository.findUltima();
    }
}
