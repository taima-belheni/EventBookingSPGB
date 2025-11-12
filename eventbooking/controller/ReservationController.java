package tn.iset.sousse.eventbooking.controller;

import tn.iset.sousse.eventbooking.entity.Reservation;
import tn.iset.sousse.eventbooking.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    // Afficher le formulaire de réservation pour un événement spécifique
    @GetMapping("/nouveau")
    public String showReservationForm(@RequestParam Long evenementId, Model model) {
        Reservation reservation = new Reservation();
        reservation.setEvenement(new tn.iset.sousse.eventbooking.entity.Evenement());
        reservation.getEvenement().setId(evenementId); // Associer l'ID de l'événement
        model.addAttribute("reservation", reservation);
        return "reservation-form"; // Nom du template Thymeleaf (reservation-form.html)
    }

    // Traiter la réservation
    @PostMapping
    public String createReservation(@ModelAttribute Reservation reservation) {
        reservationService.saveReservation(reservation);
        return "redirect:/evenements"; // Redirige vers la liste des événements après réservation
    }

    // Afficher la liste des réservations d'un utilisateur
    @GetMapping("/mes-reservations")
    public String listUserReservations(@RequestParam Long utilisateurId, Model model) {
        model.addAttribute("reservations", reservationService.getReservationsByUtilisateur(utilisateurId));
        return "mes-reservations"; // Nom du template Thymeleaf (mes-reservations.html)
    }
}