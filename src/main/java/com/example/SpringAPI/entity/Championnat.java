package com.example.SpringAPI.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
@Table(name="championnats")
public class Championnat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String pays;
    private String saison;

    // Constructeurs
    public Championnat() {}
    public Championnat(String nom, String pays, String saison) {
        this.nom = nom;
        this.pays = pays;
        this.saison = saison;
    }

    // Getters
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPays() { return pays; }
    public String getSaison() { return saison; }
}
