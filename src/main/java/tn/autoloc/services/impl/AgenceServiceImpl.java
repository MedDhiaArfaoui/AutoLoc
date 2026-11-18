package tn.autoloc.services.impl;

import org.springframework.stereotype.Service;
import tn.autoloc.entities.Agence;
import tn.autoloc.repositories.AgenceRepository;
import tn.autoloc.services.AgenceService;

import java.util.List;
import java.util.Optional;
import org.springframework.transaction.annotation.Transactional;
import tn.autoloc.entities.Vehicule;
import tn.autoloc.repositories.VehiculeRepository;
import org.springframework.scheduling.annotation.Scheduled;
import java.time.LocalDateTime;


@Service
public class AgenceServiceImpl implements AgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    public AgenceServiceImpl(
            AgenceRepository agenceRepository,
            VehiculeRepository vehiculeRepository) {

        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
    }
    @Override
    public Agence ajouter(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> lister() {
        return agenceRepository.findAll();
    }

    @Override
    public Optional<Agence> chercherParId(Long id) {
        return agenceRepository.findById(id);
    }

    @Override
    public Agence modifier(Long id, Agence agence) {
        if (!agenceRepository.existsById(id)) {
            throw new IllegalArgumentException("Agence introuvable : " + id);
        }
        agence.setIdAgence(id);
        return agenceRepository.save(agence);
    }

    @Override
    public void supprimer(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new IllegalArgumentException("Agence introuvable : " + id);
        }
        agenceRepository.deleteById(id);
    }
    @Override
    public Agence modifierParId(Long id, Agence agence) {
        if (!agenceRepository.existsById(id)) {
            throw new RuntimeException("Agence introuvable : " + id);
        }

        agence.setIdAgence(id);
        return agenceRepository.save(agence);
    }
    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {

        List<Vehicule> vehicules = agence.getVehicules();

        agence.setVehicules(null);
        Agence nouvelleAgence = agenceRepository.save(agence);

        if (vehicules != null) {
            for (Vehicule vehicule : vehicules) {
                vehicule.setAgence(nouvelleAgence);
                vehiculeRepository.save(vehicule);
            }
        }

        nouvelleAgence.setVehicules(vehicules);
        return nouvelleAgence;
    }

    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        System.out.println("===== SUIVI DES AGENCES =====");
        System.out.println("Nombre total d'agences : " + agences.size());
        System.out.println("Date et heure : " + LocalDateTime.now());
    }
}

