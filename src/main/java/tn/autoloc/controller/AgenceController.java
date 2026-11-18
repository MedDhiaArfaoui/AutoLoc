package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Agence;
import tn.autoloc.services.AgenceService;
import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/agence")
public class AgenceController {

    private final AgenceService agenceService;

    @PostMapping
    public Agence ajouter(@RequestBody Agence agence) {
        return agenceService.ajouter(agence);
    }

    @GetMapping
    public List<Agence> lister() {
        return agenceService.lister();
    }

    @GetMapping("/{id}")
    public Optional<Agence> chercher(@PathVariable Long id) {
        return agenceService.chercherParId(id);
    }

    @PutMapping
    public Agence modifier(@RequestBody Agence agence) {
        return agenceService.modifier(agence.getIdAgence(), agence);
    }

    @PutMapping("/{id}")
    public Agence modifierParId(@PathVariable Long id,
                                @RequestBody Agence agence) {
        return agenceService.modifierParId(id, agence);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        agenceService.supprimer(id);
    }

    @PostMapping("/avec-vehicules")
    public Agence ajouterAvecVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }
}
