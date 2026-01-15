package com.example.SpringAPI.controller;

import com.example.SpringAPI.dto.EquipeDTO;
import com.example.SpringAPI.service.EquipeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/equipes")
@Tag(name = "Equipes")
public class EquipeController {

    private final EquipeService equipeService;

    public  EquipeController(EquipeService equipeService) {
        this.equipeService = equipeService;
    }

    @Operation(summary = "Récupérer toutes les equipes")
    @GetMapping
    public List<EquipeDTO> getAll() {
        return equipeService.getAll();
    }

    @Operation(summary = "Récupérer par Id d'equipe")
    @GetMapping("/{id}")
    public EquipeDTO getById(@PathVariable Long id) {
        return equipeService.getById(id);
    }

    @Operation(summary = "Récupérer toutes les equipes par Nom")
    @GetMapping("/nom/{nom}")
    public List<EquipeDTO> getByNom(@PathVariable String nom) {
        return equipeService.getByNom(nom);
    }
}
