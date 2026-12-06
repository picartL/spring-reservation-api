package com.polytech.polytech.mapper;

import com.polytech.polytech.dto.UtilisateurRequestDTO;
import com.polytech.polytech.dto.UtilisateurResponseDTO;
import com.polytech.polytech.entity.Utilisateur;
import org.springframework.stereotype.Component;


@Component
public class UtilisateurMapper
{
    public UtilisateurResponseDTO toResponseDTO(Utilisateur utilisateur)
    {
        return new UtilisateurResponseDTO(
                utilisateur.getId(),
                utilisateur.getNom(),
                utilisateur.getPrenom(),
                utilisateur.getMail(),
                utilisateur.getUsername());
    }

    public Utilisateur toEntity(UtilisateurRequestDTO dto)
    {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.nom());
        utilisateur.setPrenom(dto.prenom());
        utilisateur.setMail(dto.mail());
        utilisateur.setPassword(dto.password());
        utilisateur.setUsername(dto.username());
        return utilisateur;
    }
}
