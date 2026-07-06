package ar.edu.utn.frba.ddsi.climalert.models.repositories.impl;

import ar.edu.utn.frba.ddsi.climalert.models.entities.HistorialClimatico;
import ar.edu.utn.frba.ddsi.climalert.models.repositories.ClimaRepository;
import ar.edu.utn.frba.ddsi.climalert.utils.GeneradorIdSecuencial;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class inMemoryClimaRepository implements ClimaRepository {
  private final List<HistorialClimatico> climas = new ArrayList<>();
  private final GeneradorIdSecuencial generadorId = new GeneradorIdSecuencial();

  @Override
  public HistorialClimatico save(HistorialClimatico clima) {
    if (clima.getId() == null) {
      clima.setId(generadorId.siguiente());
    } else {
      climas.removeIf(c -> c.getId().equals(clima.getId()));
    }
    climas.add(clima);
    return clima;
  }

  @Override
  public Optional<HistorialClimatico> findById(Long id) {
    return climas.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst();
  }

  @Override
  public Optional<HistorialClimatico> findTopByOrderByTimestampDesc() {
    if (climas.isEmpty()) {
      return Optional.empty();
    }
    return Optional.of(climas.get(climas.size() - 1));
  }
}
