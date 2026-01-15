package com.example.SpringAPI.repository;

import com.example.SpringAPI.entity.Classement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClassementRepository extends JpaRepository<Classement, Long> {

    // Récupérer le classement par id de championnat
    List<Classement> findByChampionnatId(Long championnatId);}
