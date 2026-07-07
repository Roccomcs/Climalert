package ar.edu.utn.frba.ddsi.climalert.services.clima;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;

import java.util.List;
import java.util.Optional;

public interface ClimaService {

    /** Consulta el clima actual al proveedor externo y lo almacena. */
    MedicionClima recolectarYAlmacenar();

    /** Devuelve todo el registro historico de mediciones. */
    List<MedicionClima> obtenerHistorico();

    /** Devuelve la ultima medicion disponible, si existe. */
    Optional<MedicionClima> obtenerUltima();
}
