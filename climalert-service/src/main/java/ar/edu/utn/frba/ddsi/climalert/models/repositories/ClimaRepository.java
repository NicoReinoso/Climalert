package ar.edu.utn.frba.ddsi.climalert.models.repositories;

import ar.edu.utn.frba.ddsi.climalert.models.entities.HistorialClimatico;
import java.util.Optional;

public interface ClimaRepository {
  HistorialClimatico save(HistorialClimatico clima);
  Optional<HistorialClimatico> findById(Long id);
  Optional<HistorialClimatico> findTopByOrderByTimestampDesc();

}
