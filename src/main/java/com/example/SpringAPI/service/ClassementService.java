package com.example.SpringAPI.service;

import com.example.SpringAPI.dto.ChampionnatDTO;
import com.example.SpringAPI.dto.ClassementDTO;
import com.example.SpringAPI.repository.ClassementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassementService {

    private final ClassementRepository classementRepo;

    public ClassementService(ClassementRepository classementRepo) { this.classementRepo = classementRepo; }

    public List<ClassementDTO> getByChampionnat(Long id) {
        return classementRepo.findByChampionnatId(id).stream()
                .map(ClassementDTO::new)
                .toList();
    }

}
