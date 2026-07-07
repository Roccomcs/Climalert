package ar.edu.utn.frba.ddsi.climalert.repositories.inMemory;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta.Alerta;
import ar.edu.utn.frba.ddsi.climalert.repositories.AlertaRepository;
import ar.edu.utn.frba.ddsi.climalert.utils.GeneradorIdSecuencial;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryAlertaRepository implements AlertaRepository {

    private final List<Alerta> alertas = new ArrayList<>();
    private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

    @Override
    public List<Alerta> findAll() {
        return List.copyOf(alertas);
    }

    @Override
    public Alerta save(Alerta alerta) {
        if (alerta.getId() == null) {
            alerta.setId(generadorId.siguiente());
            alertas.add(alerta);
            return alerta;
        }
        alertas.removeIf(a -> a.getId().equals(alerta.getId()));
        alertas.add(alerta);
        return alerta;
    }

    @Override
    public boolean existePorMedicionId(Long medicionId) {
        return alertas.stream()
                .anyMatch(a -> a.getMedicion() != null
                        && medicionId.equals(a.getMedicion().getId()));
    }
}
