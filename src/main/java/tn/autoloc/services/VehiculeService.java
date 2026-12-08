package tn.autoloc.services;

import tn.autoloc.Enum.StatutVehicule;
import tn.autoloc.entities.Vehicule;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VehiculeService {

    Vehicule ajouter(Vehicule vehicule);

    List<Vehicule> lister();

    Optional<Vehicule> chercherParId(Long id);

    Vehicule modifier(Long id, Vehicule vehicule);

    void supprimer(Long id);

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByMarqueContaining(String fragment);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}

