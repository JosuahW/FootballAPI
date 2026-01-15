package com.example.SpringAPI.dto;

import com.example.SpringAPI.entity.Championnat;

// Pour éviter les "hibernateLazyInitializer": {}, dans le json

public class ChampionnatDTO {
    private Long id;
    private String nom;
    private String pays;
    private String saison;

    public ChampionnatDTO(Championnat c) {
        this.id = c.getId();
        this.nom = c.getNom();
        this.pays = c.getPays();
        this.saison = c.getSaison();
    }

    public ChampionnatDTO(Long id, String nom, String pays, String saison) {
        this.id = id;
        this.nom = nom;
        this.pays = pays;
        this.saison = saison;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPays() { return pays; }
    public String getSaison() { return saison; }
}
