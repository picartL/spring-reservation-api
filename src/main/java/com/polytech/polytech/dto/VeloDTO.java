package com.polytech.polytech.dto;

import java.util.List;
import java.util.Set;

public record VeloDTO(
        Long id,
        String nom,
        int quantite,
        String description,
        List<CoordonneesDTO> coordonnees
){}
