package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Client;
import tn.autoloc.services.ClientService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/client")
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    public Client ajouter(@RequestBody Client client) {
        return clientService.ajouter(client);
    }

    @GetMapping
    public List<Client> lister() {
        return clientService.lister();
    }

    @GetMapping("/{id}")
    public Optional<Client> chercher(@PathVariable Long id) {
        return clientService.chercherParId(id);
    }

    @PutMapping
    public Client modifier(@RequestBody Client client) {
        return clientService.modifier(client.getIdClient(), client);
    }

    @PutMapping("/{id}")
    public Client modifierParId(
            @PathVariable Long id,
            @RequestBody Client client) {

        return clientService.modifier(id, client);
    }
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        clientService.supprimer(id);
    }
}
