package com.reservation.sallefete.service;

import com.reservation.sallefete.model.Reservation;
import com.reservation.sallefete.model.Salle;
import com.reservation.sallefete.model.Utilisateur;
import com.reservation.sallefete.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final SalleService salleService;

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public Optional<Reservation> findById(Long id) {
        return reservationRepository.findById(id);
    }

    public List<Reservation> findByUtilisateur(Utilisateur utilisateur) {
        return reservationRepository.findByUtilisateurOrderByDateReservationDesc(utilisateur);
    }

    public List<Reservation> findBySalle(Salle salle) {
        return reservationRepository.findBySalle(salle);
    }

    public List<Reservation> findEnAttente() {
        return reservationRepository.findByStatut("EN_ATTENTE");
    }

    public Reservation save(Reservation reservation) {
        // Calculer le montant total
        if (reservation.getMontantTotal() == null && reservation.getSalle() != null) {
            long nombreJours = ChronoUnit.DAYS.between(
                    reservation.getDateDebut(),
                    reservation.getDateFin()
            ) + 1;
            BigDecimal montant = reservation.getSalle().getPrixParJour()
                    .multiply(BigDecimal.valueOf(nombreJours));
            reservation.setMontantTotal(montant);
        }

        // Vérifier les conflits
        if (reservation.getId() == null) {
            List<Reservation> conflits = reservationRepository.findReservationsConflictuelles(
                    reservation.getSalle().getId(),
                    reservation.getDateDebut(),
                    reservation.getDateFin()
            );
            if (!conflits.isEmpty()) {
                throw new RuntimeException("Cette salle est déjà réservée pour cette période");
            }
        }

        return reservationRepository.save(reservation);
    }

    public Reservation approuver(Long id, String commentaire) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));

        reservation.setStatut("APPROUVEE");
        reservation.setCommentaireAdmin(commentaire);
        reservation.setDateValidation(LocalDateTime.now());

        return reservationRepository.save(reservation);
    }

    public Reservation rejeter(Long id, String commentaire) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée"));

        reservation.setStatut("REJETEE");
        reservation.setCommentaireAdmin(commentaire);
        reservation.setDateValidation(LocalDateTime.now());

        return reservationRepository.save(reservation);
    }

    public void deleteById(Long id) {
        reservationRepository.deleteById(id);
    }

    public long countEnAttente() {
        return reservationRepository.countByStatut("EN_ATTENTE");
    }

    public long countApprouvees() {
        return reservationRepository.countByStatut("APPROUVEE");
    }

    public boolean isSalleDisponible(Long salleId, LocalDate dateDebut, LocalDate dateFin) {
        List<Reservation> conflits = reservationRepository.findReservationsConflictuelles(
                salleId, dateDebut, dateFin
        );
        return conflits.isEmpty();
    }
}