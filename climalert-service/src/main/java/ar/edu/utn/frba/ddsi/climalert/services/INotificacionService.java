package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.entities.HistorialClimatico;

public interface INotificacionService {
  void enviarAlerta(HistorialClimatico record);
}
