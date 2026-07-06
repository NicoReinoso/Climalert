package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.entities.HistorialClimatico;
import org.springframework.stereotype.Service;

@Service
public interface IClimaService {
  HistorialClimatico updateWeather();

}
