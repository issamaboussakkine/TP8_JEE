package com.issam.universityapi.dto;

public record EtudiantResponseDTO(
        Long id,
        String prenom,
        String nom,
        String email,
        String filiere,
        Integer age,
        String anneeInscription
) {
}