package com.example.SpringAPI.dto;

import com.example.SpringAPI.entity.Classement;

public class ClassementDTO {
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
    private ChampionnatDTO championnat;
    private EquipeDTO equipe;

    public ClassementDTO(Classement c) {
        this.id = c.getId();
        this.points = c.getPoints();
        this.position = c.getPosition();
        this.gd = c.getGd();
        this.ga = c.getGa();
        this.gf = c.getGf();
        this.d = c.getD();
        this.l = c.getL();
        this.w = c.getW();
        this.mp = c.getMp();
        this.equipe = new EquipeDTO(c.getEquipe());
        this.championnat = new ChampionnatDTO(c.getChampionnat());
    }

    public Long getId() {
        return id;
    }

    public EquipeDTO getEquipe() {
        return equipe;
    }

    public ChampionnatDTO getChampionnat() {
        return championnat;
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
}
