package com.polytech.polytech.dto;
import jakarta.validation.constraints.NotBlank;

public record UtilisateurRequestDTO(
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotBlank String mail,
              String password,
        @NotBlank String username
){}
