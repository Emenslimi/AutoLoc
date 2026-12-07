package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IJpqlService {

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Reservation> getReservationsByClient(Long idClient);

    List<Object[]> countVehiculesByAgence();

    List<Object[]> countReservationsByClient();
}