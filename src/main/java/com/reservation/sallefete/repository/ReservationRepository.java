package com.reservation.sallefete.repository;

import com.reservation.sallefete.model.Reservation;
import com.reservation.sallefete.model.Salle;
import com.reservation.sallefete.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUtilisateur(Utilisateur utilisateur);

    List<Reservation> findBySalle(Salle salle);

    List<Reservation> findByStatut(String statut);

    List<Reservation> findByUtilisateurOrderByDateReservationDesc(Utilisateur utilisateur);

    @Query("SELECT r FROM Reservation r WHERE r.salle.id = :salleId " +
            "AND r.statut = 'APPROUVEE' " +
            "AND ((r.dateDebut <= :dateFin AND r.dateFin >= :dateDebut))")
    List<Reservation> findReservationsConflictuelles(
            @Param("salleId") Long salleId,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin
    );

    @Query("SELECT COUNT(r) FROM Reservation r WHERE r.statut = :statut")
    long countByStatut(@Param("statut") String statut);
}