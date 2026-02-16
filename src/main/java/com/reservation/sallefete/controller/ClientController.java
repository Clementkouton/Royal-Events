package com.reservation.sallefete.controller;

import com.reservation.sallefete.model.Reservation;
import com.reservation.sallefete.model.Utilisateur;
import com.reservation.sallefete.service.ReservationService;
import com.reservation.sallefete.service.SalleService;
import com.reservation.sallefete.service.UtilisateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Controller
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {

    private final UtilisateurService utilisateurService;
    private final SalleService salleService;
    private final ReservationService reservationService;

    private Utilisateur getCurrentUser(Authentication authentication) {
        return utilisateurService.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        Utilisateur user = getCurrentUser(authentication);
        model.addAttribute("utilisateur", user);
        model.addAttribute("reservations", reservationService.findByUtilisateur(user));
        model.addAttribute("sallesDisponibles", salleService.findDisponibles());
        return "client/dashboard";
    }

    // ====== IMPORTANT: Routes spécifiques AVANT les routes avec {id} ======

    @GetMapping("/reservations/nouvelle")
    public String nouvelleReservationForm(@RequestParam(required = false) Long salleId,
                                          Model model,
                                          Authentication authentication) {
        Utilisateur user = getCurrentUser(authentication);
        Reservation reservation = new Reservation();
        reservation.setUtilisateur(user);

        if (salleId != null) {
            salleService.findById(salleId).ifPresent(reservation::setSalle);
        }

        model.addAttribute("reservation", reservation);
        model.addAttribute("salles", salleService.findDisponibles());
        model.addAttribute("dateMin", LocalDate.now());
        return "client/reservation-form";
    }

    @PostMapping("/reservations/nouvelle")
    public String creerReservation(@Valid @ModelAttribute Reservation reservation,
                                   BindingResult result,
                                   Authentication authentication,
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        if (result.hasErrors()) {
            model.addAttribute("salles", salleService.findDisponibles());
            model.addAttribute("dateMin", LocalDate.now());
            return "client/reservation-form";
        }

        try {
            Utilisateur user = getCurrentUser(authentication);
            reservation.setUtilisateur(user);

            // Récupérer la salle
            if (reservation.getSalle() == null || reservation.getSalle().getId() == null) {
                result.rejectValue("salle", "error.reservation", "Veuillez sélectionner une salle");
                model.addAttribute("salles", salleService.findDisponibles());
                model.addAttribute("dateMin", LocalDate.now());
                return "client/reservation-form";
            }

            var salle = salleService.findById(reservation.getSalle().getId())
                    .orElseThrow(() -> new RuntimeException("Salle non trouvée"));
            reservation.setSalle(salle);

            // Définir le statut
            reservation.setStatut("EN_ATTENTE");

            // Validation des dates
            if (reservation.getDateDebut().isBefore(LocalDate.now())) {
                result.rejectValue("dateDebut", "error.reservation",
                        "La date de début ne peut pas être dans le passé");
                model.addAttribute("salles", salleService.findDisponibles());
                model.addAttribute("dateMin", LocalDate.now());
                return "client/reservation-form";
            }

            if (reservation.getDateFin().isBefore(reservation.getDateDebut())) {
                result.rejectValue("dateFin", "error.reservation",
                        "La date de fin doit être après la date de début");
                model.addAttribute("salles", salleService.findDisponibles());
                model.addAttribute("dateMin", LocalDate.now());
                return "client/reservation-form";
            }

            if (reservation.getHeureFin().isBefore(reservation.getHeureDebut())) {
                result.rejectValue("heureFin", "error.reservation",
                        "L'heure de fin doit être après l'heure de début");
                model.addAttribute("salles", salleService.findDisponibles());
                model.addAttribute("dateMin", LocalDate.now());
                return "client/reservation-form";
            }

            // Calculer le montant
            long nombreJours = ChronoUnit.DAYS.between(
                    reservation.getDateDebut(),
                    reservation.getDateFin()
            ) + 1;
            BigDecimal montant = salle.getPrixParJour()
                    .multiply(BigDecimal.valueOf(nombreJours));
            reservation.setMontantTotal(montant);

            // Sauvegarder
            Reservation savedReservation = reservationService.save(reservation);

            if (savedReservation != null && savedReservation.getId() != null) {
                redirectAttributes.addFlashAttribute("success",
                        "Réservation créée avec succès ! Référence: #" + savedReservation.getId() +
                                ". En attente de validation par l'administrateur.");
                return "redirect:/client/dashboard";
            } else {
                throw new RuntimeException("Erreur lors de la sauvegarde de la réservation");
            }

        } catch (RuntimeException e) {
            model.addAttribute("error", "Erreur : " + e.getMessage());
            model.addAttribute("salles", salleService.findDisponibles());
            model.addAttribute("dateMin", LocalDate.now());
            return "client/reservation-form";
        }
    }

    // ====== Routes avec {id} viennent APRÈS ======

    @GetMapping("/reservations/{id}")
    public String detailsReservation(@PathVariable Long id,
                                     Model model,
                                     Authentication authentication) {
        Utilisateur user = getCurrentUser(authentication);
        Reservation reservation = reservationService.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));

        if (!reservation.getUtilisateur().getId().equals(user.getId())) {
            throw new RuntimeException("Accès non autorisé");
        }

        model.addAttribute("reservation", reservation);
        return "client/reservation-details";
    }

    @PostMapping("/reservations/{id}/annuler")
    public String annulerReservation(@PathVariable Long id,
                                     Authentication authentication,
                                     RedirectAttributes redirectAttributes) {
        try {
            Utilisateur user = getCurrentUser(authentication);
            Reservation reservation = reservationService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));

            if (!reservation.getUtilisateur().getId().equals(user.getId())) {
                throw new RuntimeException("Accès non autorisé");
            }

            if (reservation.isApprouvee() && reservation.getDateDebut().isBefore(LocalDate.now().plusDays(3))) {
                redirectAttributes.addFlashAttribute("error",
                        "Impossible d'annuler une réservation moins de 3 jours avant la date");
                return "redirect:/client/dashboard";
            }

            reservationService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Réservation annulée avec succès");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de l'annulation : " + e.getMessage());
        }

        return "redirect:/client/dashboard";
    }

    @GetMapping("/profil")
    public String profil(Model model, Authentication authentication) {
        Utilisateur user = getCurrentUser(authentication);
        model.addAttribute("utilisateur", user);
        return "client/profil";
    }

    @PostMapping("/profil")
    public String updateProfil(@Valid @ModelAttribute Utilisateur utilisateur,
                               BindingResult result,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "client/profil";
        }

        try {
            Utilisateur user = getCurrentUser(authentication);
            utilisateurService.updateProfil(user.getId(), utilisateur);
            redirectAttributes.addFlashAttribute("success", "Profil mis à jour avec succès");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de la mise à jour : " + e.getMessage());
        }

        return "redirect:/client/profil";
    }

    @GetMapping("/salles")
    public String listeSalles(Model model) {
        model.addAttribute("salles", salleService.findDisponibles());
        return "client/salles";
    }
}
