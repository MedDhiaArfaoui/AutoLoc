package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Vehicule;
import tn.autoloc.services.VehiculeService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final VehiculeService vehiculeService;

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
}

