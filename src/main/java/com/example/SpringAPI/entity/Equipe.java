package com.example.SpringAPI.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name="equipes")
public class Equipe {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String nom;

    @ManyToOne
    @JoinColumn(name="championnat_id")
    private Championnat championnat;

    public Equipe() {}

    public Equipe(String nom, Championnat championnat) {
        this.nom = nom;
        this.championnat = championnat;
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public Championnat getChampionnat() { return championnat; }
}
