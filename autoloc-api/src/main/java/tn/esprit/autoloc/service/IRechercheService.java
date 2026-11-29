package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IRechercheService {

    List<Vehicule> rechercherVehiculesParMarque(String marque);

    List<Vehicule> rechercherVehiculesParCategorie(CategorieVehicule categorie);

    List<Vehicule> rechercherVehiculesDisponibles();

    List<Agence> rechercherAgencesParVille(String ville);

    List<Vehicule> rechercherVehiculesMarqueContient(String chaine);

    List<Vehicule> rechercherVehiculesModeleCommencePar(String prefixe);

    List<Agence> rechercherAgencesNomTerminePar(String suffixe);

    List<Vehicule> rechercherVehiculesTarifSuperieurA(BigDecimal tarif);

    List<Vehicule> rechercherVehiculesTarifInferieurA(BigDecimal tarif);

    List<Vehicule> rechercherVehiculesTarifSuperieurOuEgalA(BigDecimal tarif);

    List<Vehicule> rechercherVehiculesParMarqueEtDisponibles(String marque);

    List<Vehicule> rechercherVehiculesSuvOuBerline();

    List<Vehicule> rechercherVehiculesParMarqueEtTarifInferieurA(String marque, BigDecimal tarif);

    List<Reservation> rechercherReservationsDateDebutApres(LocalDate date);

    List<Reservation> rechercherReservationsDateFinAvant(LocalDate date);

    List<Maintenance> rechercherMaintenancesDateFinEntre(LocalDate debut, LocalDate fin);

    List<Vehicule> afficherVehiculesDisponiblesTriesTarifAsc();

    List<Vehicule> afficherVehiculesTriesTarifDesc();
}