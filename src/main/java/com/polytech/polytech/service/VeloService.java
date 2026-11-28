package com.polytech.polytech.service;

import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.entity.Velo;
import com.polytech.polytech.error.TreeNotFoundException;
import com.polytech.polytech.repository.VeloRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.exception.BadRequestException;


import java.util.List;

@Service
@Transactional
public class VeloService
{
    private final VeloRepository veloRepository;

    @Autowired
    public VeloService(VeloRepository veloRepository)
    {
        this.veloRepository = veloRepository;
    }

    public Velo addVelo(Velo velo)
    {
        return veloRepository.save(velo);
    }

    public void deleteVelo(Velo velo)
    {
        veloRepository.delete(velo);
    }


    public Velo FindVelo(Long id) {
        return veloRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vélo introuvable avec l'id " + id));

    }

    public List<Velo> FindAllVelo()
    {
        return veloRepository.findAll();
    }

    public Velo UpdateVelo(Long id, Velo velo)
    {

        Velo existing = FindVelo(id);          // lance NotFoundException si le vélo n'existe pas
        existing.setNom(velo.getNom());
        existing.setQuantite(velo.getQuantite());
        existing.setDescription(velo.getDescription());
        return veloRepository.save(existing);
    }
}
