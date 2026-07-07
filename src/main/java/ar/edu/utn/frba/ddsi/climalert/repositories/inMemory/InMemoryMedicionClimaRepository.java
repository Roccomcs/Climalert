package ar.edu.utn.frba.ddsi.climalert.repositories.inMemory;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.repositories.MedicionClimaRepository;
import ar.edu.utn.frba.ddsi.climalert.utils.GeneradorIdSecuencial;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryMedicionClimaRepository implements MedicionClimaRepository {

    private final List<MedicionClima> mediciones = new ArrayList<>();
    private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

    @Override
    public List<MedicionClima> findAll() {
        return List.copyOf(mediciones);
    }

    @Override
    public Optional<MedicionClima> findById(Long id) {
        return mediciones.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<MedicionClima> findUltima() {
        return mediciones.stream()
                .max(Comparator.comparing(MedicionClima::getRegistradoEn));
    }

    @Override
    public MedicionClima save(MedicionClima medicion) {
        if (medicion.getId() == null) {
            medicion.setId(generadorId.siguiente());
            mediciones.add(medicion);
            return medicion;
        }
        mediciones.removeIf(m -> m.getId().equals(medicion.getId()));
        mediciones.add(medicion);
        return medicion;
    }
}
