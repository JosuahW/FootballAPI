package com.example.SpringAPI.dto;

import com.example.SpringAPI.entity.Equipe;

public class EquipeDTO {
    private Long id;
    private String nom;
    private ChampionnatDTO championnat;

    public EquipeDTO(Equipe e) {
        this.id = e.getId();
        this.nom = e.getNom();
        this.championnat = new ChampionnatDTO(e.getChampionnat());
    }

    public Long getId() {
        return id;
    }

    public ChampionnatDTO getChampionnat() {
        return championnat;
    }

    public String getNom() {
        return nom;
    }
}
