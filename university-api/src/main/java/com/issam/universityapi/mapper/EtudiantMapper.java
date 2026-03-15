package com.issam.universityapi.mapper;

import com.issam.universityapi.dto.EtudiantRequestDTO;
import com.issam.universityapi.dto.EtudiantResponseDTO;
import com.issam.universityapi.entity.EtudiantEntity;
import org.springframework.stereotype.Component;

@Component
public class EtudiantMapper {

    public EtudiantEntity toEntity(EtudiantRequestDTO dto) {
        EtudiantEntity etudiant = new EtudiantEntity();
        etudiant.setPrenom(dto.prenom());
        etudiant.setNom(dto.nom());
        etudiant.setEmail(dto.email());
        etudiant.setFiliere(dto.filiere());
        etudiant.setAge(dto.age());
        return etudiant;
    }

    public EtudiantResponseDTO toResponseDTO(EtudiantEntity etudiant) {
        return new EtudiantResponseDTO(
                etudiant.getId(),
                etudiant.getPrenom(),
                etudiant.getNom(),
                etudiant.getEmail(),
                etudiant.getFiliere(),
                etudiant.getAge(),
                null
        );
    }

    public void updateEntityFromDTO(EtudiantRequestDTO dto, EtudiantEntity etudiant) {
        etudiant.setPrenom(dto.prenom());
        etudiant.setNom(dto.nom());
        etudiant.setEmail(dto.email());
        etudiant.setFiliere(dto.filiere());
        etudiant.setAge(dto.age());
    }
}