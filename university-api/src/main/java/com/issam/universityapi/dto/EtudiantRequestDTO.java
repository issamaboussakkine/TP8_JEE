package com.issam.universityapi.dto;

import jakarta.validation.constraints.*;

public record EtudiantRequestDTO(

        @NotBlank(message = "Le prénom est obligatoire")
        String prenom,

        @NotBlank(message = "Le nom est obligatoire")
        String nom,

        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Format d'email invalide")
        String email,

        @NotBlank(message = "La filière est obligatoire")
        String filiere,

        @NotNull(message = "L'âge est obligatoire")
        @Min(value = 16, message = "L'âge minimal est 16")
        @Max(value = 100, message = "L'âge maximal est 100")
        Integer age,

        @Pattern(regexp = "^(202[3-9]|203[0-9])$", message = "Année d'inscription invalide")
        String anneeInscription
) {
}