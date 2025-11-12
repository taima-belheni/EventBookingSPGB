package tn.iset.sousse.eventbooking.controller;

import tn.iset.sousse.eventbooking.entity.*;
import tn.iset.sousse.eventbooking.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    // Form inscri
    @GetMapping("/inscription")
    public String showInscriptionForm(Model model) {
        model.addAttribute("utilisateur", new Participant()); // Par défaut un Participant
        model.addAttribute("roles", new String[]{"PARTICIPANT", "ORGANISATEUR"}); // Limiter aux deux rôles
        return "inscription"; // Nom du template Thymeleaf (inscription.html)
    }

    @PostMapping("/inscription")
    public String registerUtilisateur(@ModelAttribute("utilisateur") Utilisateur utilisateur, @RequestParam String role) {
        Utilisateur newUtilisateur;
        switch (role) {
            case "ORGANISATEUR":
                newUtilisateur = new Organisateur();
                break;
            case "PARTICIPANT":
            default:
                newUtilisateur = new Participant();
                break;
        }

        newUtilisateur.setNom(utilisateur.getNom());
        newUtilisateur.setEmail(utilisateur.getEmail());
        newUtilisateur.setMotDePasse(utilisateur.getMotDePasse());
        newUtilisateur.setTelephone(utilisateur.getTelephone());

        utilisateurService.saveUtilisateur(newUtilisateur);
        return "redirect:/utilisateurs/connexion"; // Redirige vers la page de connexion après inscription
    }

    //form conx
    @GetMapping("/connexion")
    public String showConnexionForm() {
        return "connexion"; // Nom du template Thymeleaf (connexion.html)
    }

    // Afficher le formulaire de modification des informations personnelles
    @GetMapping("/modifier")
    public String showUpdateForm(@RequestParam Long id, Model model) {
        model.addAttribute("utilisateur", utilisateurService.getUtilisateurById(id).orElse(null));
        return "modifier-utilisateur"; // Nom du template Thymeleaf (modifier-utilisateur.html)
    }

    // Traiter la modification des informations personnelles
    @PostMapping("/modifier")
    public String updateUtilisateur(@ModelAttribute("utilisateur") Utilisateur utilisateur) {
        utilisateurService.saveUtilisateur(utilisateur);
        return "redirect:/utilisateurs/connexion"; // Redirige vers la page de connexion après modification
    }
}