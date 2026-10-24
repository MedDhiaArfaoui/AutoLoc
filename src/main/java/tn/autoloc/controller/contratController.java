package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Contrat;
import tn.autoloc.services.ContratService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
public class contratController {

    private final ContratService contratService;

    @PostMapping
    public Contrat ajoutcontrat(@RequestBody Contrat contrat) {
        return contratService.ajouter(contrat);
    }
    @GetMapping
    public List<Contrat> listerContrats() {
        return contratService.lister();
    }
    @GetMapping("/{id}")
    public Optional<Contrat> chercherContrat(@PathVariable Long id) {
        return contratService.chercherParId(id);
    }
    @PutMapping
    public Contrat modifierContrat(@RequestBody Contrat contrat) {
        return contratService.modifier(contrat);
    }
    @PutMapping("/{id}")
    public Contrat modifierContratParId(
            @PathVariable Long id,
            @RequestBody Contrat contrat) {
        return contratService.modifierParId(id, contrat);
    }
    @DeleteMapping("/{id}")
    public void supprimerContrat(@PathVariable Long id) {
        contratService.supprimer(id);
    }
}

