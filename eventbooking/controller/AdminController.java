package tn.iset.sousse.eventbooking.controller;

import tn.iset.sousse.eventbooking.entity.Evenement;
import tn.iset.sousse.eventbooking.entity.Organisateur;
import tn.iset.sousse.eventbooking.entity.Utilisateur;
import tn.iset.sousse.eventbooking.service.EvenementService;
import tn.iset.sousse.eventbooking.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UtilisateurService utilisateurService;

    @Autowired
    private EvenementService evenementService;

    // Afficher la liste des organisateurs en attente d'approbation
    @GetMapping("/organisateurs")
    public String listOrganisateurs(Model model) {
        model.addAttribute("organisateurs", utilisateurService.getOrganisateursNonApprouves());
        return "admin-organisateurs"; // Nom du template Thymeleaf (admin-organisateurs.html)
    }

    // Approuver un organisateur
    @PostMapping("/organisateurs/approuver")
    public String approveOrganisateur(@RequestParam Long id) {
        Utilisateur utilisateur = utilisateurService.getUtilisateurById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé."));
        if (utilisateur instanceof Organisateur) {
            ((Organisateur) utilisateur).setApprouve(true);
            utilisateurService.saveUtilisateur(utilisateur);
        }
        return "redirect:/admin/organisateurs";
    }

    // Afficher la liste de tous les utilisateurs (pour suppression)
    @GetMapping("/utilisateurs")
    public String listUtilisateurs(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.getAllUtilisateurs());
        return "admin-utilisateurs"; // Nom du template Thymeleaf (admin-utilisateurs.html)
    }

    // Supprimer un utilisateur
    @PostMapping("/utilisateurs/supprimer")
    public String deleteUtilisateur(@RequestParam Long id) {
        utilisateurService.deleteUtilisateur(id);
        return "redirect:/admin/utilisateurs";
    }

    // Afficher la liste de tous les événements (pour désactivation)
    @GetMapping("/evenements")
    public String listEvenements(Model model) {
        model.addAttribute("evenements", evenementService.getAllEvenements());
        return "admin-evenements"; // Nom du template Thymeleaf (admin-evenements.html)
    }

    // Désactiver un événement
    @PostMapping("/evenements/desactiver")
    public String desactiverEvenement(@RequestParam Long id) {
        Evenement evenement = evenementService.getEvenementById(id)
                .orElseThrow(() -> new IllegalArgumentException("Événement non trouvé."));
        evenement.setActif(false);
        evenementService.saveEvenement(evenement);
        return "redirect:/admin/evenements";
    }
}