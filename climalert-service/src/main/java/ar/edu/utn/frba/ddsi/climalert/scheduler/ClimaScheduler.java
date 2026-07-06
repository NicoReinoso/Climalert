package ar.edu.utn.frba.ddsi.climalert.scheduler;

import ar.edu.utn.frba.ddsi.climalert.services.IClimaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaScheduler {
    private final IClimaService climaService;

    public ClimaScheduler(IClimaService climaService) {
      this.climaService = climaService;
    }

    @Scheduled(fixedRate = 300000)
    public void updateWeather() {
      climaService.updateWeather();
    }
}
