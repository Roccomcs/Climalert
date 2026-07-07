package ar.edu.utn.frba.ddsi.climalert.external.notificaciones;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;

/**
 * Abstraccion del canal de notificacion de alertas.
 */
public interface NotificacionesService {

    /**
     * Notifica una alerta climatica con el detalle completo de la medicion.
     *
     * @return {@code true} si la notificacion se envio correctamente.
     */
    boolean notificarAlerta(MedicionClima medicion);
}
