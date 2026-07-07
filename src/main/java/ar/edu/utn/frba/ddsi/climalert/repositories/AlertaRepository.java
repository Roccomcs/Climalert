package ar.edu.utn.frba.ddsi.climalert.repositories;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta.Alerta;

import java.util.List;

public interface AlertaRepository {
    List<Alerta> findAll();
    Alerta save(Alerta alerta);
    boolean existePorMedicionId(Long medicionId);
}
