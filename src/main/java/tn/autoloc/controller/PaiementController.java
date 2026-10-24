
package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Paiement;
import tn.autoloc.services.PaiementService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/paiement")
public class PaiementController {

    private final PaiementService paiementService;

    @PostMapping
    public Paiement ajouter(@RequestBody Paiement paiement) {
        return paiementService.ajouter(paiement);
    }

    @GetMapping
    public List<Paiement> lister() {
        return paiementService.lister();
    }

    @GetMapping("/{id}")
    public Optional<Paiement> chercher(@PathVariable Long id) {
        return paiementService.chercherParId(id);
    }

    @PutMapping
    public Paiement modifier(@RequestBody Paiement paiement) {
        return paiementService.modifier(
                paiement.getIdPaiement(), paiement);
    }

    @PutMapping("/{id}")
    public Paiement modifierParId(
            @PathVariable Long id,
            @RequestBody Paiement paiement) {
        return paiementService.modifier(id, paiement);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        paiementService.supprimer(id);
    }
}
