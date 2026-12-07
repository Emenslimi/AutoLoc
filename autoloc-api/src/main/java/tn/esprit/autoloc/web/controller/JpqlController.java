package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IJpqlService;

import java.util.List;

@RestController
@RequestMapping("/api/jpql")
@RequiredArgsConstructor
public class JpqlController {

    private final IJpqlService jpqlService;

    @GetMapping("/vehicules/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return jpqlService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/reservations/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return jpqlService.getReservationsByClient(idClient);
    }

    @GetMapping("/vehicules/count-by-agence")
    public List<Object[]> countVehiculesByAgence() {
        return jpqlService.countVehiculesByAgence();
    }

    @GetMapping("/reservations/count-by-client")
    public List<Object[]> countReservationsByClient() {
        return jpqlService.countReservationsByClient();
    }
}