package com.example.SpringAPI.controller;


import com.example.SpringAPI.dto.ChampionnatDTO;
import com.example.SpringAPI.service.ChampionnatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/championnats")
@Tag(name = "Championnats")
public class ChampionnatController {

    private final ChampionnatService championnatService;

    public ChampionnatController(ChampionnatService championnatService) {
        this.championnatService = championnatService;
    }

    @Operation(summary = "Récupérer tous les championnats")
    @GetMapping
    public List<ChampionnatDTO> getAll() {
        return championnatService.getAll();
    }

    @Operation(summary = "Récupérer par Id")
    @GetMapping("/{id}")
    public ChampionnatDTO getById(@PathVariable Long id) {
        return championnatService.getById(id);
    }

    @Operation(summary = "Récupérer par Nom")
    @GetMapping("/nom/{nom}")
    public List<ChampionnatDTO> getByNom(@PathVariable String nom) {
        return championnatService.getByNom(nom);
    }

    @Operation(summary = "Récupérer par pays")
    @GetMapping("/pays/{pays}")
    public List<ChampionnatDTO> getByPays(@PathVariable String pays) {
        return championnatService.getByPays(pays);
    }
}
