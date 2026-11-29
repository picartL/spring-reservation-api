package com.polytech.polytech.service;

import com.polytech.polytech.dto.UtilisateurLoguerResponseDTO;
import com.polytech.polytech.dto.UtilisateurRequestDTO;
import com.polytech.polytech.dto.UtilisateurResponseDTO;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.mapper.UtilisateurLoguerMapper;
import com.polytech.polytech.mapper.UtilisateurMapper;
import com.polytech.polytech.repository.UtilisateurRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UtilisateurService
{
    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final UtilisateurLoguerMapper utilisateurLoguerMapper;

    public UtilisateurService(UtilisateurRepository utilisateurRepository,
                              UtilisateurMapper utilisateurMapper,
                              UtilisateurLoguerMapper utilisateurLoguerMapper)
    {
        this.utilisateurRepository = utilisateurRepository;
        this.utilisateurMapper = utilisateurMapper;
        this.utilisateurLoguerMapper = utilisateurLoguerMapper;
    }

    public UtilisateurResponseDTO addUtilisateur(UtilisateurRequestDTO dto)
    {
        if (utilisateurRepository.existsByUsername(dto.username()))
        {
            throw new BadRequestException("Ce nom d'utilisateur est déjà utilisé");
        }
        if (utilisateurRepository.existsByMail(dto.mail()))
        {
            throw new BadRequestException("Ce mail est déjà utilisé");
        }
        Utilisateur saved = utilisateurRepository.save(utilisateurMapper.toEntity(dto));
        return utilisateurMapper.toResponseDTO(saved);
    }

    public void deleteUtilisateur(Long id)
    {
        utilisateurRepository.delete(findEntity(id));
    }

    public UtilisateurResponseDTO FindUtilisateur(Long id)
    {
        return utilisateurMapper.toResponseDTO(findEntity(id));
    }

    public UtilisateurLoguerResponseDTO FindUtilisateurLoguer(Long id)
    {
        return utilisateurLoguerMapper.toResponseDTO(findEntity(id));
    }

    public List<UtilisateurResponseDTO> FindAllUtilisateur()
    {
        return utilisateurRepository.findAll().stream().map(utilisateurMapper::toResponseDTO).toList();
    }

    public UtilisateurResponseDTO UpdateUtilisateur(Long id, UtilisateurRequestDTO dto)
    {
        Utilisateur existing = findEntity(id);   // lance NotFoundException si absent

        if (utilisateurRepository.existsByUsernameAndIdNot(dto.username(), id))
        {
            throw new BadRequestException("Ce nom d'utilisateur est déjà utilisé");
        }
        if (utilisateurRepository.existsByMailAndIdNot(dto.mail(), id))
        {
            throw new BadRequestException("Ce mail est déjà utilisé");
        }

        existing.setNom(dto.nom());
        existing.setPrenom(dto.prenom());
        existing.setMail(dto.mail());
        existing.setUsername(dto.username());
        if (dto.password() != null && !dto.password().isBlank())
        {
            existing.setPassword(dto.password());
        }
        return utilisateurMapper.toResponseDTO(utilisateurRepository.save(existing));
    }

    // renvoie l'entité : réservé aux autres services (ReservationService)
    public Utilisateur findEntity(Long id)
    {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable avec l'id " + id));
    }
}