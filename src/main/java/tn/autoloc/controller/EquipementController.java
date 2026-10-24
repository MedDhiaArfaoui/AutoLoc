package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Equipement;
import tn.autoloc.services.EquipementService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/equipement")
public class EquipementController {

    private final EquipementService equipementService;

    // CREATE
    @PostMapping
    public Equipement ajouter(@RequestBody Equipement equipement) {
        return equipementService.ajouter(equipement);
    }

    // READ ALL
    @GetMapping
    public List<Equipement> lister() {
        return equipementService.lister();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Optional<Equipement> chercher(@PathVariable Long id) {
        return equipementService.chercherParId(id);
    }

    // UPDATE sans ID dans l'URL
    @PutMapping
    public Equipement modifier(@RequestBody Equipement equipement) {
        return equipementService.modifier(
                equipement.getIdEquipement(), equipement);
    }

    // UPDATE avec ID dans l'URL
    @PutMapping("/{id}")
    public Equipement modifierParId(
            @PathVariable Long id,
            @RequestBody Equipement equipement) {
        return equipementService.modifier(id, equipement);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        equipementService.supprimer(id);
    }
}
