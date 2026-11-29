package com.polytech.polytech.dto;

import java.time.LocalDateTime;

public record ReservationResponseDTO(
        Long id,
        Integer reservation,
        LocalDateTime date_debut,
        LocalDateTime date_fin,
        UtilisateurResumeDTO utilisateur,
        VeloResumeDTO velo
){}