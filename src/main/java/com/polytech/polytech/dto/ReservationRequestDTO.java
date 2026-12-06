package com.polytech.polytech.dto;

import java.time.LocalDateTime;

public record ReservationRequestDTO(
        Integer reservation,
        LocalDateTime date_debut,
        LocalDateTime date_fin,
        Long utilisateurId,
        Long veloId
){}