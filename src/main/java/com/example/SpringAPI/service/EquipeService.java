package com.example.SpringAPI.service;

import com.example.SpringAPI.dto.EquipeDTO;
import com.example.SpringAPI.repository.EquipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipeService {

    private final EquipeRepository equipeRepo;

    public  EquipeService(EquipeRepository equipeRepo) {
        this.equipeRepo = equipeRepo;
    }

    // Récupérer toutes les equipes
    public List<EquipeDTO> getAll() {
        return equipeRepo.findAll().stream()
                .map(EquipeDTO::new)
                .toList();
    }

    // Récupérer l'equipe par Id
    public EquipeDTO getById(Long id) {
        return equipeRepo.findById(id)
                .map(EquipeDTO::new)
                .orElse(null);
    }

    // Récupérer toutes les equipes par Nom
    public List<EquipeDTO> getByNom(String nom) {
        return equipeRepo.findByNom(nom).stream()
                .map(EquipeDTO::new)
                .toList();
    }
}
