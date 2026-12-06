package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.ReservationRequestDTO;
import com.polytech.polytech.dto.ReservationResponseDTO;
import com.polytech.polytech.dto.UtilisateurResumeDTO;
import com.polytech.polytech.dto.VeloResumeDTO;
import com.polytech.polytech.entity.Reservation;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.entity.Velo;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper
{
    public ReservationResponseDTO toResponseDTO(Reservation reservation)
    {
        Utilisateur u = reservation.getUtilisateur();
        Velo v = reservation.getVelo();

        return new ReservationResponseDTO(
                reservation.getId(),
                reservation.getReservation(),
                reservation.getDate_debut(),
                reservation.getDate_fin(),
                u == null ? null : new UtilisateurResumeDTO(u.getId(), u.getUsername()),
                v == null ? null : new VeloResumeDTO(v.getId(), v.getNom()));
    }

    // l'utilisateur et le vélo sont chargés par le service à partir des id du DTO
    public Reservation toEntity(ReservationRequestDTO dto, Utilisateur utilisateur, Velo velo)
    {
        return new Reservation(null, dto.reservation(), dto.date_debut(), dto.date_fin(), utilisateur, velo);
    }
}