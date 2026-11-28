package com.polytech.polytech.service;

import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.error.TreeNotFoundException;
import com.polytech.polytech.repository.UtilisateurRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        return utilisateurRepository.save(utilisateur);
    }

    public void deleteUtilisateur(Utilisateur utilisateur)
    {
        utilisateurRepository.delete(utilisateur);
    }

    public Utilisateur FindUtilisateur(Long id)  { return utilisateurRepository.findById(id).orElseThrow(() -> new TreeNotFoundException("Utilisateur " + id + " introuvable"));  }

    public List<Utilisateur> FindAllUtilisateur()
    {
        return utilisateurRepository.findAll();
    }

    public void UpdateUtilisateur(Long id, Utilisateur utilisateur)
    {
        if(id.equals(utilisateur.getId()))
        {
            Optional<Utilisateur> oldUtilisateur = utilisateurRepository.findById(id);
            utilisateurRepository.delete(oldUtilisateur.orElseThrow((() -> new TreeNotFoundException("Utilisateur " + id + " introuvable"))));
            utilisateurRepository.save(utilisateur);
        }
    }
}
