package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
@Transactional
public class AffectationServiceImpl implements IAffectationService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new RuntimeException("Employe introuvable : " + idEmploye));

        Agence ancienneAgence = employe.getAgence();
        if (ancienneAgence != null) {
            if (ancienneAgence.getEmployes() != null) {
                ancienneAgence.getEmployes().remove(employe);
            }
            employe.setAgence(null);
        }

        return employeRepository.save(employe);
    }

    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new RuntimeException("Employe introuvable : " + idEmploye));
        Agence nouvelleAgence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + idAgence));

        if (employe.getAgence() != null && !employe.getAgence().getIdAgence().equals(idAgence)) {
            desaffecterEmploye(idEmploye);
        }

        if (nouvelleAgence.getEmployes() == null) {
            nouvelleAgence.setEmployes(new ArrayList<>());
        }
        if (!nouvelleAgence.getEmployes().contains(employe)) {
            nouvelleAgence.getEmployes().add(employe);
        }
        employe.setAgence(nouvelleAgence);

        return employeRepository.save(employe);
    }

    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + idVehicule));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + idAgence));

        Agence ancienneAgence = vehicule.getAgence();
        if (ancienneAgence != null && !ancienneAgence.getIdAgence().equals(idAgence) && ancienneAgence.getVehicules() != null) {
            ancienneAgence.getVehicules().remove(vehicule);
        }

        if (agence.getVehicules() == null) {
            agence.setVehicules(new ArrayList<>());
        }
        if (!agence.getVehicules().contains(vehicule)) {
            agence.getVehicules().add(vehicule);
        }
        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + idEquipement));

        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }

        if (equipement.getVehicules() == null) {
            equipement.setVehicules(new ArrayList<>());
        }
        if (!equipement.getVehicules().contains(vehicule)) {
            equipement.getVehicules().add(vehicule);
        }

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + idEquipement));

        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().remove(equipement);
        }
        if (equipement.getVehicules() != null) {
            equipement.getVehicules().remove(vehicule);
        }

        return vehiculeRepository.save(vehicule);
    }
}