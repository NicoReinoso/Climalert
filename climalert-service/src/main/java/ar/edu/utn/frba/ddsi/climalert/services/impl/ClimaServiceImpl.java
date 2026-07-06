package ar.edu.utn.frba.ddsi.climalert.services.impl;

import ar.edu.utn.frba.ddsi.climalert.clients.WeatherApiClient;
import ar.edu.utn.frba.ddsi.climalert.dto.ClimaResponse;
import ar.edu.utn.frba.ddsi.climalert.models.entities.HistorialClimatico;
import ar.edu.utn.frba.ddsi.climalert.models.repositories.ClimaRepository;
import ar.edu.utn.frba.ddsi.climalert.services.IClimaService;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class ClimaServiceImpl implements IClimaService {

  private final WeatherApiClient weatherApiClient;
  private final ClimaRepository climaRepository;

  public ClimaServiceImpl(WeatherApiClient weatherApiClient,
                      ClimaRepository climaRepository) {
    this.weatherApiClient = weatherApiClient;
    this.climaRepository = climaRepository;
  }

  @Override
  public HistorialClimatico updateWeather() {

    ClimaResponse response = weatherApiClient.getCurrentWeather();

    HistorialClimatico historial = HistorialClimatico.builder()
        .temperatura(response.getCurrent().getTemperatura())
        .humedad(response.getCurrent().getHumedad())
        .timestamp(LocalDateTime.now())
        .build();

    return climaRepository.save(historial);
  }
}
