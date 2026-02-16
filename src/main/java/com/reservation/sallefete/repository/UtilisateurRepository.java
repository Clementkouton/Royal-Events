package com.reservation.sallefete.repository;

import com.reservation.sallefete.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Utilisateur> findByRole(String role);

    List<Utilisateur> findByActif(Boolean actif);

    List<Utilisateur> findByNomContainingIgnoreCase(String nom);
}