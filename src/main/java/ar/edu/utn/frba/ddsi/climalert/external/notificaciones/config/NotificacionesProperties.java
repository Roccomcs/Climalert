package ar.edu.utn.frba.ddsi.climalert.external.notificaciones.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/**
 * Configuracion de las notificaciones por correo. Prefijo: {@code notificaciones}.
 * (El servidor SMTP se configura aparte en {@code spring.mail}).
 */
@Data
@ConfigurationProperties(prefix = "notificaciones")
public class NotificacionesProperties {

    /** Remitente de los correos de alerta. */
    private String from = "alertas@climalert.com";

    /** Destinatarios de los correos de alerta. */
    private List<String> destinatarios = List.of(
            "admin@clima.com",
            "emergencias@clima.com",
            "meteorologia@clima.com"
    );
}
