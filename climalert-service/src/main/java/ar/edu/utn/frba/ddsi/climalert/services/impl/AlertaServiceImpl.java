package ar.edu.utn.frba.ddsi.climalert.services.impl;

import ar.edu.utn.frba.ddsi.climalert.models.entities.HistorialClimatico;
import ar.edu.utn.frba.ddsi.climalert.models.repositories.ClimaRepository;
import ar.edu.utn.frba.ddsi.climalert.services.IAlertaService;
import ar.edu.utn.frba.ddsi.climalert.services.INotificacionService;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class AlertaServiceImpl implements IAlertaService {
  private final ClimaRepository climaRepository;
  private final INotificacionService notificacionService;

  public AlertaServiceImpl(ClimaRepository climaRepository,
                           INotificacionService notificacionService) {
    this.climaRepository = climaRepository;
    this.notificacionService = notificacionService;
  }

  @Override
  public void procesarAlertas() {

    Optional<HistorialClimatico> climaOpt = climaRepository.findTopByOrderByTimestampDesc();

    if (climaOpt.isEmpty()) {
      return;
    }

    HistorialClimatico clima = climaOpt.get();

    if (esCondicionCritica(clima) && !clima.getAlertaEnviada()) { // si no hago esto voy a estar enviando la alerta una y otra vez cada minuto
      notificacionService.enviarAlerta(clima);
      clima.setAlertaEnviada(true);
      climaRepository.save(clima);
    }
  }

  private boolean esCondicionCritica(HistorialClimatico clima) {
    return clima.getTemperatura() > 35
        && clima.getHumedad() > 60;
  }
}

