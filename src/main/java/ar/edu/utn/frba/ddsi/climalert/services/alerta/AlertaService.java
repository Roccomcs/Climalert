package ar.edu.utn.frba.ddsi.climalert.services.alerta;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.alerta.Alerta;

import java.util.List;

public interface AlertaService {

    /** Evalua la ultima medicion disponible y, si corresponde, genera y notifica una alerta. */
    void evaluarUltima();

    /** Devuelve el registro de alertas generadas. */
    List<Alerta> obtenerAlertas();
}
