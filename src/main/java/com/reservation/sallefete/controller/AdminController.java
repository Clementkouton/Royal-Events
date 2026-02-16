package com.reservation.sallefete.controller;

import com.reservation.sallefete.model.Reservation;
import com.reservation.sallefete.model.Salle;
import com.reservation.sallefete.model.Utilisateur;
import com.reservation.sallefete.service.FileStorageService;
import com.reservation.sallefete.service.ReservationService;
import com.reservation.sallefete.service.SalleService;
import com.reservation.sallefete.service.UtilisateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UtilisateurService utilisateurService;
    private final SalleService salleService;
    private final ReservationService reservationService;
    private final FileStorageService fileStorageService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalSalles", salleService.findAll().size());
        model.addAttribute("totalClients", utilisateurService.findClients().size());
        model.addAttribute("totalReservations", reservationService.findAll().size());
        model.addAttribute("reservationsEnAttente", reservationService.countEnAttente());
        model.addAttribute("reservationsApprouvees", reservationService.countApprouvees());
        model.addAttribute("dernieresReservations", reservationService.findEnAttente());
        return "admin/dashboard";
    }

    // === GESTION DES SALLES ===

    @GetMapping("/salles")
    public String listeSalles(Model model) {
        model.addAttribute("salles", salleService.findAll());
        return "admin/salles";
    }

    @GetMapping("/salles/nouvelle")
    public String nouvelleSalleForm(Model model) {
        model.addAttribute("salle", new Salle());
        return "admin/salle-form";
    }

    @GetMapping("/salles/{id}/edit")
    public String editSalleForm(@PathVariable Long id, Model model) {
        Salle salle = salleService.findById(id)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée"));
        model.addAttribute("salle", salle);
        return "admin/salle-form";
    }

    @PostMapping("/salles/save")
    public String saveSalle(@Valid @ModelAttribute Salle salle,
                            BindingResult result,
                            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                            RedirectAttributes redirectAttributes,
                            Model model) {
        if (result.hasErrors()) {
            return "admin/salle-form";
        }

        try {
            // Gérer l'upload de l'image
            if (imageFile != null && !imageFile.isEmpty()) {
                // Supprimer l'ancienne image si elle existe
                if (salle.getId() != null && salle.getImageUrl() != null) {
                    fileStorageService.deleteFile(salle.getImageUrl());
                }

                // Sauvegarder la nouvelle image
                String imageUrl = fileStorageService.storeFile(imageFile);
                salle.setImageUrl(imageUrl);
            }

            salleService.save(salle);
            redirectAttributes.addFlashAttribute("success",
                    "Salle " + (salle.getId() == null ? "créée" : "modifiée") + " avec succès");
            return "redirect:/admin/salles";

        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de la sauvegarde : " + e.getMessage());
            return "admin/salle-form";
        }
    }

    @PostMapping("/salles/{id}/delete")
    public String deleteSalle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            Salle salle = salleService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Salle non trouvée"));

            // Supprimer l'image associée
            if (salle.getImageUrl() != null) {
                fileStorageService.deleteFile(salle.getImageUrl());
            }

            salleService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Salle supprimée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/admin/salles";
    }

    @PostMapping("/salles/{id}/toggle-disponibilite")
    public String toggleDisponibilite(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            salleService.toggleDisponibilite(id);
            redirectAttributes.addFlashAttribute("success", "Disponibilité modifiée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de la modification : " + e.getMessage());
        }
        return "redirect:/admin/salles";
    }

    // === GESTION DES UTILISATEURS ===

    @GetMapping("/utilisateurs")
    public String listeUtilisateurs(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.findClients());
        return "admin/utilisateurs";
    }

    @GetMapping("/utilisateurs/{id}")
    public String detailsUtilisateur(@PathVariable Long id, Model model) {
        Utilisateur utilisateur = utilisateurService.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("reservations", reservationService.findByUtilisateur(utilisateur));
        return "admin/utilisateur-details";
    }

    @PostMapping("/utilisateurs/{id}/delete")
    public String deleteUtilisateur(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            utilisateurService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Utilisateur supprimé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/admin/utilisateurs";
    }

    // === GESTION DES RESERVATIONS ===

    @GetMapping("/reservations")
    public String listeReservations(Model model) {
        model.addAttribute("reservations", reservationService.findAll());
        model.addAttribute("reservationsEnAttente", reservationService.findEnAttente());
        return "admin/reservations";
    }

    @GetMapping("/reservations/{id}")
    public String detailsReservation(@PathVariable Long id, Model model) {
        Reservation reservation = reservationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));
        model.addAttribute("reservation", reservation);
        return "admin/reservation-details";
    }

    @PostMapping("/reservations/{id}/approuver")
    public String approuverReservation(@PathVariable Long id,
                                       @RequestParam(required = false) String commentaire,
                                       RedirectAttributes redirectAttributes) {
        try {
            reservationService.approuver(id, commentaire);
            redirectAttributes.addFlashAttribute("success", "Réservation approuvée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de l'approbation : " + e.getMessage());
        }
        return "redirect:/admin/reservations";
    }

    @PostMapping("/reservations/{id}/rejeter")
    public String rejeterReservation(@PathVariable Long id,
                                     @RequestParam(required = false) String commentaire,
                                     RedirectAttributes redirectAttributes) {
        try {
            reservationService.rejeter(id, commentaire);
            redirectAttributes.addFlashAttribute("success", "Réservation rejetée");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors du rejet : " + e.getMessage());
        }
        return "redirect:/admin/reservations";
    }

    @PostMapping("/reservations/{id}/delete")
    public String deleteReservation(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            reservationService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Réservation supprimée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/admin/reservations";
    }
}
