package com.example.SpringAPI.service;

import com.example.SpringAPI.entity.Championnat;
import com.example.SpringAPI.dto.ChampionnatDTO;
import com.example.SpringAPI.repository.ChampionnatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChampionnatService {

    private final ChampionnatRepository championnatRepo;

    public ChampionnatService(ChampionnatRepository championnatRepo) {
        this.championnatRepo = championnatRepo;
    }

    // Récupérer tous les championnats
    public List<ChampionnatDTO> getAll() {
        return championnatRepo.findAll().stream()
                .map(ChampionnatDTO::new)
                .toList();
    }

    // Récupérer le championnat par Id
    public ChampionnatDTO getById(Long id) {
        return championnatRepo.findById(id)
                .map(ChampionnatDTO::new)
                .orElse(null);
    }


    // Récupérer tous les championnats par Nom
    public List<ChampionnatDTO> getByNom(String nom) {
        return championnatRepo.findByNom(nom).stream()
                .map(ChampionnatDTO::new)
                .toList();
    }

    // Récupérer tous les championnats par Pays
    public List<ChampionnatDTO> getByPays(String pays) {
        return championnatRepo.findByPays(pays).stream()
                .map(ChampionnatDTO::new)
                .toList();
    }
}
