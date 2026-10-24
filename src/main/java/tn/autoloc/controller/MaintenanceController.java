package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Maintenance;
import tn.autoloc.services.MaintenanceService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    @PostMapping
    public Maintenance ajouter(@RequestBody Maintenance maintenance) {
        return maintenanceService.ajouter(maintenance);
    }

    @GetMapping
    public List<Maintenance> lister() {
        return maintenanceService.lister();
    }

    @GetMapping("/{id}")
    public Optional<Maintenance> chercher(@PathVariable Long id) {
        return maintenanceService.chercherParId(id);
    }

    @PutMapping
    public Maintenance modifier(@RequestBody Maintenance maintenance) {
        return maintenanceService.modifier(
                maintenance.getIdMaintenance(), maintenance);
    }

    @PutMapping("/{id}")
    public Maintenance modifierParId(
            @PathVariable Long id,
            @RequestBody Maintenance maintenance) {
        return maintenanceService.modifier(id, maintenance);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        maintenanceService.supprimer(id);
    }
}

