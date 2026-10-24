package tn.autoloc.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.autoloc.entities.Reservation;
import tn.autoloc.services.ReservationService;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public Reservation ajouter(@RequestBody Reservation reservation) {
        return reservationService.ajouter(reservation);
    }


    @GetMapping
    public List<Reservation> lister() {
        return reservationService.lister();
    }


    @GetMapping("/{id}")
    public Optional<Reservation> chercher(@PathVariable Long id) {
        return reservationService.chercherParId(id);
    }


    @PutMapping
    public Reservation modifier(@RequestBody Reservation reservation) {
        return reservationService.modifier(
                reservation.getIdReservation(), reservation);
    }


    @PutMapping("/{id}")
    public Reservation modifierParId(
            @PathVariable Long id,
            @RequestBody Reservation reservation) {
        return reservationService.modifier(id, reservation);
    }


    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        reservationService.supprimer(id);
    }
}
