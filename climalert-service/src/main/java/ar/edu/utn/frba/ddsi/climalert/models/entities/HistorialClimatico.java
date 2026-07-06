package ar.edu.utn.frba.ddsi.climalert.models.entities;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class HistorialClimatico {
  private Long id;
  private Double temperatura;
  private Integer humedad;
  private LocalDateTime timestamp;
  @Builder.Default
  private Boolean alertaEnviada = false;
}
