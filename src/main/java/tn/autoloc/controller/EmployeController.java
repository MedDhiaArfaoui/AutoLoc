package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Employe;
import tn.autoloc.services.EmployeService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/employe")
public class EmployeController {

    private final EmployeService employeService;

    @PostMapping
    public Employe ajouter(@RequestBody Employe employe) {
        return employeService.ajouter(employe);
    }
    @GetMapping
    public List<Employe> lister() {
        return employeService.lister();
    }

    @GetMapping("/{id}")
    public Optional<Employe> chercher(@PathVariable Long id) {
        return employeService.chercherParId(id);
    }

    @PutMapping
    public Employe modifier(@RequestBody Employe employe) {
        return employeService.modifier(
                employe.getIdEmploye(), employe);
    }

    @PutMapping("/{id}")
    public Employe modifierParId(
            @PathVariable Long id,
            @RequestBody Employe employe) {
        return employeService.modifier(id, employe);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        employeService.supprimer(id);
    }


    @PutMapping("/{idEmploye}/desaffecter")
    public Employe desaffecter(@PathVariable Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }

    @PutMapping("/{idEmploye}/affecter/{idAgence}")
    public Employe affecter(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {

        return employeService.affecterEmploye(idEmploye, idAgence);
    }

}
