package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.UtilisateurLoguerRequestDTO;
import com.polytech.polytech.dto.UtilisateurLoguerResponseDTO;
import com.polytech.polytech.entity.Utilisateur;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurLoguerMapper
{
    public UtilisateurLoguerResponseDTO toResponseDTO(Utilisateur utilisateur)
    {
        return new UtilisateurLoguerResponseDTO(utilisateur.getId(), utilisateur.getUsername(), utilisateur.getMail());
    }

    public Utilisateur toEntity(UtilisateurLoguerRequestDTO dto)
    {
        return new Utilisateur(null, dto.username(), dto.mail(), dto.password());
    }
}