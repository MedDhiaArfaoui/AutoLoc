package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.Enum.CategorieVehicule;
import tn.autoloc.Enum.StatutVehicule;
import tn.autoloc.entities.Vehicule;
import tn.autoloc.services.VehiculeService;

import java.math.BigDecimal;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final VehiculeService vehiculeService;

    @GetMapping("/recherche/marque")
    public List<VehiculeRecherche> findByMarque(@RequestParam String marque) {
        return resultats(vehiculeService.findByMarque(marque));
    }

    @GetMapping("/recherche/marque-contient")
    public List<VehiculeRecherche> findByMarqueContaining(@RequestParam String fragment) {
        return resultats(vehiculeService.findByMarqueContaining(fragment));
    }

    @GetMapping("/recherche/tarif-superieur")
    public List<VehiculeRecherche> findByTarifJournalierGreaterThan() {
        return resultats(vehiculeService.findByTarifJournalierGreaterThan(BigDecimal.valueOf(100)));
    }

    @GetMapping("/recherche/marque-disponible")
    public List<VehiculeRecherche> findByMarqueAndStatut(@RequestParam String marque) {
        return resultats(vehiculeService.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE));
    }

    @GetMapping("/recherche/disponibles-par-tarif")
    public List<VehiculeRecherche> findByStatutOrderByTarifJournalierAsc() {
        return resultats(vehiculeService.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE));
    }

    // CREATE
    @PostMapping
    public Vehicule ajouter(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouter(vehicule);
    }

    // READ ALL
    @GetMapping
    public List<Vehicule> lister() {
        return vehiculeService.lister();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Optional<Vehicule> chercher(@PathVariable Long id) {
        return vehiculeService.chercherParId(id);
    }

    // UPDATE sans ID dans l'URL
    @PutMapping
    public Vehicule modifier(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifier(
                vehicule.getIdVehicule(), vehicule);
    }

    // UPDATE avec ID dans l'URL
    @PutMapping("/{id}")
    public Vehicule modifierParId(
            @PathVariable Long id,
            @RequestBody Vehicule vehicule) {
        return vehiculeService.modifier(id, vehicule);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        vehiculeService.supprimer(id);
    }

    private static List<VehiculeRecherche> resultats(List<Vehicule> vehicules) {
        return vehicules.stream().map(vehicule -> new VehiculeRecherche(
                vehicule.getIdVehicule(), vehicule.getImmatriculation(), vehicule.getMarque(),
                vehicule.getModele(), vehicule.getCategorie(), vehicule.getTarifJournalier(),
                vehicule.getStatut())).toList();
    }

    public record VehiculeRecherche(Long idVehicule, String immatriculation, String marque, String modele,
                                    CategorieVehicule categorie, BigDecimal tarifJournalier, StatutVehicule statut) {
    }
}

