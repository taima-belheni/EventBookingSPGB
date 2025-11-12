package tn.iset.sousse.eventbooking.controller;

import eventbookingSPGB.eventbooking.entity.Evenement;
import eventbookingSOGB.eventbooking.service.EvenementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/evenements")
public class EvenementController {

    @Autowired
    private EvenementService evenementService;

    // Afficher la liste des événements
    @GetMapping
    public String listEvenements(Model model) {
        model.addAttribute("evenements", evenementService.getAllEvenements());
        return "evenements"; // Nom du template Thymeleaf (evenements.html)
    }

    // Afficher le formulaire de création d'événement
    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("evenement", new Evenement());
        return "evenement-form"; // Nom du template Thymeleaf (evenement-form.html)
    }

    // Traiter la création d'un événement
    @PostMapping
    public String createEvenement(Evenement evenement) {
        evenementService.saveEvenement(evenement);
        return "redirect:/evenements"; // Redirige vers la liste des événements après création
    }
}