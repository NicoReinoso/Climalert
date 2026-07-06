package ar.edu.utn.frba.ddsi.climalert.scheduler;

import ar.edu.utn.frba.ddsi.climalert.services.IAlertaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertScheduler {

  private final IAlertaService alertaService;

  public AlertScheduler(IAlertaService alertaService) {
    this.alertaService = alertaService;
  }

  @Scheduled(fixedRate = 60000)
  public void procesarAlertas() {
    alertaService.procesarAlertas();
  }
}