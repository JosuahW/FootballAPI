package com.example.SpringAPI.controller;

import com.example.SpringAPI.dto.ClassementDTO;
import com.example.SpringAPI.service.ClassementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/classement")
@Tag(name="Classement")
public class ClassementController {

    private final ClassementService classementService;

    public ClassementController(ClassementService classementService) {this.classementService = classementService;}

    @Operation(summary="Récupérer le classement par id de championnat")
    @GetMapping("/{id}")
    public List<ClassementDTO> getByChampionnatId(@PathVariable Long id) { return classementService.getByChampionnat(id); }
}
