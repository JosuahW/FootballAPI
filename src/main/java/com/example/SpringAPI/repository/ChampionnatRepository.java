package com.example.SpringAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.SpringAPI.entity.Championnat;
import java.util.List;

public interface ChampionnatRepository extends JpaRepository<Championnat, Long> {

    // Récupérer tous les championnats avec le meme nom (ex: Ligue1 saison 2023-2024 et ligue1 saison 2024-2025)
    List<Championnat> findByNom(String name);

    // Récupérer tous les championnats d’un pays donné
    List<Championnat> findByPays(String pays);
}
