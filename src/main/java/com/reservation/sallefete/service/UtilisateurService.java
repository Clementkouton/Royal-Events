package com.reservation.sallefete.service;

import com.reservation.sallefete.model.Utilisateur;
import com.reservation.sallefete.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public List<Utilisateur> findAll() {
        return utilisateurRepository.findAll();
    }

    public Optional<Utilisateur> findById(Long id) {
        return utilisateurRepository.findById(id);
    }

    public Optional<Utilisateur> findByEmail(String email) {
        return utilisateurRepository.findByEmail(email);
    }

    public List<Utilisateur> findClients() {
        return utilisateurRepository.findByRole("CLIENT");
    }

    public Utilisateur save(Utilisateur utilisateur) {
        if (utilisateur.getId() == null) {
            // Nouveau utilisateur - encoder le mot de passe
            utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        } else {
            // Mise à jour - garder l'ancien mot de passe si vide
            Utilisateur existing = utilisateurRepository.findById(utilisateur.getId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
            if (utilisateur.getPassword() == null || utilisateur.getPassword().isEmpty()) {
                utilisateur.setPassword(existing.getPassword());
            } else {
                utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
            }
        }
        return utilisateurRepository.save(utilisateur);
    }

    public void register(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new RuntimeException("Un compte avec cet email existe déjà");
        }
        utilisateur.setRole("CLIENT");
        utilisateur.setActif(true);
        save(utilisateur);
    }

    public void deleteById(Long id) {
        utilisateurRepository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return utilisateurRepository.existsByEmail(email);
    }

    public void updateProfil(Long id, Utilisateur utilisateurUpdate) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        utilisateur.setNom(utilisateurUpdate.getNom());
        utilisateur.setTelephone(utilisateurUpdate.getTelephone());
        utilisateur.setAdresse(utilisateurUpdate.getAdresse());

        if (utilisateurUpdate.getPassword() != null && !utilisateurUpdate.getPassword().isEmpty()) {
            utilisateur.setPassword(passwordEncoder.encode(utilisateurUpdate.getPassword()));
        }

        utilisateurRepository.save(utilisateur);
    }
}