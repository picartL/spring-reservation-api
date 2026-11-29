package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.VeloDTO;
import com.polytech.polytech.entity.Velo;
import org.springframework.stereotype.Component;

import java.util.HashSet;

@Component
public class VeloMapper
{
    private final CoordonneesMapper coordonneesMapper;

    public VeloMapper(CoordonneesMapper coordonneesMapper)
    {
        this.coordonneesMapper = coordonneesMapper;
    }

    public VeloDTO toDTO(Velo velo)
    {
        return new VeloDTO(
                velo.getId(),
                velo.getNom(),
                velo.getQuantite(),
                velo.getDescription(),
                velo.getCoordonnees().stream().map(coordonneesMapper::toDTO).toList());
    }

    // les coordonnées ne se créent pas ici : elles passent par /api/coordonnees
    public Velo toEntity(VeloDTO dto)
    {
        return new Velo(null, dto.nom(), dto.quantite(), dto.description(), new HashSet<>(), new HashSet<>());
    }
}