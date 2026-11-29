package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IRechercheService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recherches")
@RequiredArgsConstructor
public class RechercheController {

    private final IRechercheService rechercheService;

    // 1. Marque exacte
    @GetMapping("/vehicules/marque")
    public List<Vehicule> parMarque(@RequestParam String marque) {
        return rechercheService.rechercherVehiculesParMarque(marque);
    }

    // 2. Categorie donnee
    @GetMapping("/vehicules/categorie")
    public List<Vehicule> parCategorie(@RequestParam CategorieVehicule categorie) {
        return rechercheService.rechercherVehiculesParCategorie(categorie);
    }

    // 3. Statut DISPONIBLE
    @GetMapping("/vehicules/disponibles")
    public List<Vehicule> disponibles() {
        return rechercheService.rechercherVehiculesDisponibles();
    }

    // 4. Agences par ville
    @GetMapping("/agences/ville")
    public List<Agence> agencesParVille(@RequestParam String ville) {
        return rechercheService.rechercherAgencesParVille(ville);
    }

    // 5. Marque contient chaine
    @GetMapping("/vehicules/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam String chaine) {
        return rechercheService.rechercherVehiculesMarqueContient(chaine);
    }

    // 6. Modele commence par chaine
    @GetMapping("/vehicules/modele-commence")
    public List<Vehicule> modeleCommence(@RequestParam String prefixe) {
        return rechercheService.rechercherVehiculesModeleCommencePar(prefixe);
    }

    // 7. Agences nom termine par chaine
    @GetMapping("/agences/nom-termine")
    public List<Agence> agencesNomTermine(@RequestParam String suffixe) {
        return rechercheService.rechercherAgencesNomTerminePar(suffixe);
    }

    // 8. Tarif > 100 DT (ou parametre tarif, defaut 100)
    @GetMapping("/vehicules/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return rechercheService.rechercherVehiculesTarifSuperieurA(tarif);
    }

    // 9. Tarif < 50 DT (ou parametre tarif, defaut 50)
    @GetMapping("/vehicules/tarif-inferieur")
    public List<Vehicule> tarifInferieur(@RequestParam(defaultValue = "50") BigDecimal tarif) {
        return rechercheService.rechercherVehiculesTarifInferieurA(tarif);
    }

    // 10. Tarif >= 80 DT (ou parametre tarif, defaut 80)
    @GetMapping("/vehicules/tarif-superieur-egal")
    public List<Vehicule> tarifSuperieurEgal(@RequestParam(defaultValue = "80") BigDecimal tarif) {
        return rechercheService.rechercherVehiculesTarifSuperieurOuEgalA(tarif);
    }

    // 11. Marque AND DISPONIBLE
    @GetMapping("/vehicules/marque-disponible")
    public List<Vehicule> marqueEtDisponible(@RequestParam String marque) {
        return rechercheService.rechercherVehiculesParMarqueEtDisponibles(marque);
    }

    // 12. SUV OR BERLINE
    @GetMapping("/vehicules/suv-ou-berline")
    public List<Vehicule> suvOuBerline() {
        return rechercheService.rechercherVehiculesSuvOuBerline();
    }

    // 13. Marque AND tarif < 100 DT
    @GetMapping("/vehicules/marque-tarif-inferieur")
    public List<Vehicule> marqueEtTarifInferieur(
            @RequestParam String marque,
            @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return rechercheService.rechercherVehiculesParMarqueEtTarifInferieurA(marque, tarif);
    }

    // 14. Reservations dateDebut > date
    @GetMapping("/reservations/date-debut-apres")
    public List<Reservation> reservationsDateDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return rechercheService.rechercherReservationsDateDebutApres(date);
    }

    // 15. Reservations dateFin < date
    @GetMapping("/reservations/date-fin-avant")
    public List<Reservation> reservationsDateFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return rechercheService.rechercherReservationsDateFinAvant(date);
    }

    // 16. Maintenances dateFin BETWEEN debut AND fin
    @GetMapping("/maintenances/date-fin-entre")
    public List<Maintenance> maintenancesDateFinEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return rechercheService.rechercherMaintenancesDateFinEntre(debut, fin);
    }

    // 17. Vehicules disponibles tries par tarif croissant
    @GetMapping("/vehicules/disponibles/tri-tarif-asc")
    public List<Vehicule> disponiblesTriTarifAsc() {
        return rechercheService.afficherVehiculesDisponiblesTriesTarifAsc();
    }

    // 18. Vehicules tries par tarif decroissant
    @GetMapping("/vehicules/tri-tarif-desc")
    public List<Vehicule> triTarifDesc() {
        return rechercheService.afficherVehiculesTriesTarifDesc();
    }
}