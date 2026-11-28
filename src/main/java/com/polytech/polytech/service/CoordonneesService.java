package com.polytech.polytech.service;

import com.polytech.polytech.entity.Coordonnees;
import com.polytech.polytech.error.TreeNotFoundException;
import com.polytech.polytech.repository.CoordonneesRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CoordonneesService
{
    private final CoordonneesRepository coordonneesRepository;

    @Autowired
    public CoordonneesService(CoordonneesRepository coordonneesRepository)
    {
        this.coordonneesRepository = coordonneesRepository;
    }

    public Coordonnees addCoordonnees(Coordonnees coordonnees)
    {
        return coordonneesRepository.save(coordonnees);
    }

    public void deleteCoordonnees(Coordonnees coordonnees)
    {
        coordonneesRepository.delete(coordonnees);
    }

    public Coordonnees FindCoordonnees(Long id)
    {
        return coordonneesRepository.findById(id).orElseThrow(() -> new TreeNotFoundException("Coordonnees " + id + " introuvables"));
    }

    public List<Coordonnees> FindAllCoordonnees()
    {
        return coordonneesRepository.findAll();
    }

    public void UpdateCoordonnees(Long id, Coordonnees coordonnees)
    {
        if(id.equals(coordonnees.getId()))
        {
            Optional<Coordonnees> oldCoordonnees = coordonneesRepository.findById(id);
            coordonneesRepository.delete(oldCoordonnees.orElseThrow((() -> new TreeNotFoundException("Coordonnees " + id + " introuvables"))));
            coordonneesRepository.save(coordonnees);
        }
    }
}
