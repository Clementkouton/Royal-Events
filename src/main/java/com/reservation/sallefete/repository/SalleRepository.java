package com.reservation.sallefete.repository;

import com.reservation.sallefete.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Long> {

    List<Salle> findByDisponible(Boolean disponible);

    List<Salle> findByCapaciteGreaterThanEqual(Integer capacite);

    List<Salle> findByNomContainingIgnoreCase(String nom);

    @Query("SELECT s FROM Salle s WHERE s.disponible = true AND s.id NOT IN " +
            "(SELECT r.salle.id FROM Reservation r WHERE r.statut = 'APPROUVEE' " +
            "AND ((r.dateDebut <= :dateFin AND r.dateFin >= :dateDebut)))")
    List<Salle> findSallesDisponiblesPourPeriode(
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin
    );
}