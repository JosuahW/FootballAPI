package com.example.SpringAPI.repository;

import com.example.SpringAPI.entity.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipeRepository extends JpaRepository<Equipe, Long> {

    // Récupérer toutes les equipes avec le meme nom
    List<Equipe> findByNom(String nom);
}
