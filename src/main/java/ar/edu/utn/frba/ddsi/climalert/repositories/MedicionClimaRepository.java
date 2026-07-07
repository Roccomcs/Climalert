package ar.edu.utn.frba.ddsi.climalert.repositories;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;

import java.util.List;
import java.util.Optional;

public interface MedicionClimaRepository {
    List<MedicionClima> findAll();
    Optional<MedicionClima> findById(Long id);
    Optional<MedicionClima> findUltima();
    MedicionClima save(MedicionClima medicion);
}
