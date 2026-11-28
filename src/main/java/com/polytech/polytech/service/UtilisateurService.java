package com.polytech.polytech.service;

import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.repository.UtilisateurRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.exception.BadRequestException;

import java.util.List;


@Service
@Transactional
public class UtilisateurService
{
    private final UtilisateurRepository utilisateurRepository;

    @Autowired
    public UtilisateurService(UtilisateurRepository utilisateurRepository)
    {
        this.utilisateurRepository = utilisateurRepository;
    }

    public Utilisateur addUtilisateur(Utilisateur utilisateur)
    {
        if (utilisateurRepository.existsByUsername(utilisateur.getUsername()))
        {
            throw new BadRequestException("Ce nom d'utilisateur est déjà utilisé");
        }
        if (utilisateurRepository.existsByMail(utilisateur.getMail()))
        {
            throw new BadRequestException("Ce mail est déjà utilisé");
        }
        return utilisateurRepository.save(utilisateur);
    }

    public void deleteUtilisateur(Utilisateur utilisateur)
    {
        utilisateurRepository.delete(utilisateur);
    }


    public Utilisateur FindUtilisateur(Long id)
    {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable avec l'id " + id));
    }

    public List<Utilisateur> FindAllUtilisateur()
    {
        return utilisateurRepository.findAll();
    }

    public Utilisateur UpdateUtilisateur(Long id, Utilisateur utilisateur)
    {
        Utilisateur existing = FindUtilisateur(id);   // lance NotFoundException si absent

        if (utilisateurRepository.existsByUsernameAndIdNot(utilisateur.getUsername(), id))
        {

            throw new BadRequestException("Ce nom d'utilisateur est déjà utilisé");

        }
        if (utilisateurRepository.existsByMailAndIdNot(utilisateur.getMail(), id))
        {
            throw new BadRequestException("Ce mail est déjà utilisé");
        }

        existing.setNom(utilisateur.getNom());
        existing.setPrenom(utilisateur.getPrenom());
        existing.setMail(utilisateur.getMail());
        existing.setUsername(utilisateur.getUsername());
        existing.setPassword(utilisateur.getPassword());
        return utilisateurRepository.save(existing);
    }
}
