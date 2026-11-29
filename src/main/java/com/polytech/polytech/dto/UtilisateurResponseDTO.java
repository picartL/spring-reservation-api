package com.polytech.polytech.dto;

public record UtilisateurResponseDTO(
        Long id,
        String nom,
        String prenom,
        String mail,
        String username
){}
