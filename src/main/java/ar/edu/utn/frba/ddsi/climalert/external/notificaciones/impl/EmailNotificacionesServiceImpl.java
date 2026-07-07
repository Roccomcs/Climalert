package ar.edu.utn.frba.ddsi.climalert.external.notificaciones.impl;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.external.notificaciones.NotificacionMailFactory;
import ar.edu.utn.frba.ddsi.climalert.external.notificaciones.NotificacionesService;
import ar.edu.utn.frba.ddsi.climalert.external.notificaciones.config.NotificacionesProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

/**
 * Envia las alertas por correo electronico a los destinatarios configurados.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmailNotificacionesServiceImpl implements NotificacionesService {

    private final MailSender mailSender;
    private final NotificacionMailFactory mailFactory;
    private final NotificacionesProperties properties;

    @Override
    public boolean notificarAlerta(MedicionClima medicion) {
        SimpleMailMessage mensaje = mailFactory.crearCorreoAlerta(medicion);
        try {
            mailSender.send(mensaje);
            log.info("Alerta enviada a {}", properties.getDestinatarios());
            return true;
        } catch (MailException ex) {
            // No se propaga: la falla de mail no debe frenar el ciclo de monitoreo.
            log.error("No se pudo enviar la alerta por correo", ex);
            return false;
        }
    }
}
