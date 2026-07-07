package ar.edu.utn.frba.ddsi.climalert.external.notificaciones;

import ar.edu.utn.frba.ddsi.climalert.domain.entities.clima.MedicionClima;
import ar.edu.utn.frba.ddsi.climalert.external.notificaciones.config.NotificacionesProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Component;

/**
 * Construye el correo de alerta a partir de una medicion critica.
 */
@Component
@RequiredArgsConstructor
public class NotificacionMailFactory {

    private final NotificacionesProperties properties;

    public SimpleMailMessage crearCorreoAlerta(MedicionClima medicion) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(properties.getFrom());
        message.setTo(properties.getDestinatarios().toArray(String[]::new));
        message.setSubject("[Climalert] Alerta climatica en " + medicion.getUbicacion());
        message.setText(construirCuerpo(medicion));
        return message;
    }

    private String construirCuerpo(MedicionClima m) {
        return """
                Se ha detectado una condicion climatica peligrosa.

                Ubicacion:    %s
                Temperatura:  %.1f C
                Humedad:      %.1f %%
                Condicion:    %s
                Viento:       %.1f km/h
                Registrado:   %s

                -- Climalert
                """.formatted(
                m.getUbicacion(),
                m.getTemperaturaC(),
                m.getHumedad(),
                m.getCondicion(),
                m.getVientoKph(),
                m.getRegistradoEn()
        );
    }
}
