package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.CoordonneesDTO;
import com.polytech.polytech.entity.Coordonnees;
import com.polytech.polytech.entity.Velo;
import org.springframework.stereotype.Component;

@Component
public class CoordonneesMapper
{
    public CoordonneesDTO toDTO(Coordonnees coordonnees)
    {
        Velo velo = coordonnees.getVelo();
        return new CoordonneesDTO(
                coordonnees.getId(),
                coordonnees.getLatitude(),
                coordonnees.getLongitude(),
                velo == null ? null : velo.getId());
    }

    // le vélo est chargé par le service à partir de veloId
    public Coordonnees toEntity(CoordonneesDTO dto, Velo velo)
    {
        return new Coordonnees(null, dto.latitude(), dto.longitude(), velo);
    }
}
