package tn.autoloc.services.impl;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.autoloc.Enum.StatutVehicule;
import tn.autoloc.entities.Vehicule;
import tn.autoloc.repositories.VehiculeRepository;
import tn.autoloc.services.VehiculeService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculeServiceImpl implements VehiculeService {

    private final VehiculeRepository vehiculeRepository;

    public VehiculeServiceImpl(VehiculeRepository vehiculeRepository) {
        this.vehiculeRepository = vehiculeRepository;
    }

    @Override
    public Vehicule ajouter(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> lister() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Optional<Vehicule> chercherParId(Long id) {
        return vehiculeRepository.findById(id);
    }

    @Override
    public Vehicule modifier(Long id, Vehicule vehicule) {
        if (!vehiculeRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "Véhicule introuvable : " + id
            );
        }

        vehicule.setIdVehicule(id);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void supprimer(Long id) {
        vehiculeRepository.deleteById(id);
    }


    @Override
    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> findByMarqueContaining(String fragment) {
        return vehiculeRepository.findByMarqueContaining(fragment);
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut) {
        return vehiculeRepository.findByMarqueAndStatut(marque, statut);
    }

    @Override
    public List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut) {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(statut);
    }

    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {

        List<Vehicule> vehicules = vehiculeRepository.findAll();

        System.out.println("===== ACTUALISATION VEHICULES =====");

        System.out.println("Nombre total de vehicules : "
                + vehicules.size());

        System.out.println("Date et heure : " + LocalDateTime.now());
    }

    @Scheduled(cron = "*/10 * * * * *", zone = "Africa/Tunis")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("===== RAPPORT HEBDOMADAIRE VEHICULES =====");
        System.out.println("Nombre total de vehicules : " + vehicules.size());
        System.out.println("Date et heure de generation : " + LocalDateTime.now());
    }

}

