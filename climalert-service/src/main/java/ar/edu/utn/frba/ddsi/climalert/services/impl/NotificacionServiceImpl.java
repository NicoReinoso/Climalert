package ar.edu.utn.frba.ddsi.climalert.services.impl;

import ar.edu.utn.frba.ddsi.climalert.models.entities.HistorialClimatico;
import ar.edu.utn.frba.ddsi.climalert.services.INotificacionService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificacionServiceImpl implements INotificacionService { // el envio no es funcinal, modificar application.properties para que lo sea
  private final JavaMailSender mailSender;

  public NotificacionServiceImpl(JavaMailSender mailSender) {
    this.mailSender = mailSender;
  }

  public void enviarAlerta(HistorialClimatico clima) {

    SimpleMailMessage mensaje = new SimpleMailMessage();

    mensaje.setTo(
        "admin@clima.com",
        "emergencias@clima.com",
        "meteorologia@clima.com"
    );

    mensaje.setSubject("⚠ Alerta climática");

    mensaje.setText(
        """
        Se detectó una condición climática crítica.

        Temperatura: %.1f °C
        Humedad: %d %%
        Fecha y hora: %s
        """
            .formatted(
                clima.getTemperatura(),
                clima.getHumedad(),
                clima.getTimestamp()
            )
    );

    mailSender.send(mensaje);
  }
}
