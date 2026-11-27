package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.VeloDTO;
import com.polytech.polytech.entity.Velo;
import org.springframework.stereotype.Component;

@Component
public class VeloMapper
{
    public VeloDTO toDTO(Velo velo)
    {
        return new VeloDTO(velo.getId(),velo.getNom(),velo.getQuantite(),velo.getDescription(),velo.getCoordonnees(),velo.getReservations());
    }

    public Velo toEntity(VeloDTO veloDTO)
    {
        return new Velo(veloDTO.id(),veloDTO.nom(),veloDTO.quantite(),veloDTO.description(), veloDTO.coordonnees(), veloDTO.reservations());
    }
}