package com.reservation.sallefete.service;

import com.reservation.sallefete.model.Salle;
import com.reservation.sallefete.repository.SalleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SalleService {

    private final SalleRepository salleRepository;

    public List<Salle> findAll() {
        return salleRepository.findAll();
    }

    public Optional<Salle> findById(Long id) {
        return salleRepository.findById(id);
    }

    public List<Salle> findDisponibles() {
        return salleRepository.findByDisponible(true);
    }

    public List<Salle> findByCapaciteMinimum(Integer capacite) {
        return salleRepository.findByCapaciteGreaterThanEqual(capacite);
    }

    public List<Salle> findSallesDisponiblesPourPeriode(LocalDate dateDebut, LocalDate dateFin) {
        return salleRepository.findSallesDisponiblesPourPeriode(dateDebut, dateFin);
    }

    public Salle save(Salle salle) {
        return salleRepository.save(salle);
    }

    public void deleteById(Long id) {
        salleRepository.deleteById(id);
    }

    public List<Salle> searchByNom(String nom) {
        return salleRepository.findByNomContainingIgnoreCase(nom);
    }

    public Salle toggleDisponibilite(Long id) {
        Salle salle = salleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée"));
        salle.setDisponible(!salle.getDisponible());
        return salleRepository.save(salle);
    }
}