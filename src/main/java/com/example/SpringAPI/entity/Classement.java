package com.example.SpringAPI.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name="classements")
public class Classement {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private Long mp;
    private Long w;
    private Long d;
    private Long l;
    private Long gf;
    private Long ga;
    private Long gd;
    private Long points;
    private Long position;

    @ManyToOne
    @JoinColumn(name="championnat_id")
    private Championnat championnat;

    @ManyToOne
    @JoinColumn(name="equipe_id")
    private Equipe equipe;

    public Classement() {}

    public Classement(Championnat championnat, Long id, Equipe equipe, Long mp, Long w, Long d, Long l, Long gf, Long ga, Long gd, Long points, Long position) {
        this.championnat = championnat;
        this.id = id;
        this.equipe = equipe;
        this.mp = mp;
        this.w = w;
        this.d = d;
        this.l = l;
        this.gf = gf;
        this.ga = ga;
        this.gd = gd;
        this.points = points;
        this.position = position;
    }

    public Long getId() {
        return id;
    }

    public Long getPosition() {
        return position;
    }

    public Long getPoints() {
        return points;
    }

    public Long getGd() {
        return gd;
    }

    public Long getGa() {
        return ga;
    }

    public Long getGf() {
        return gf;
    }

    public Long getL() {
        return l;
    }

    public Long getW() {
        return w;
    }

    public Long getD() {
        return d;
    }

    public Long getMp() {
        return mp;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public Championnat getChampionnat() {
        return championnat;
    }
}
