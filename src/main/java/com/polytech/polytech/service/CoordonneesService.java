package com.polytech.polytech.service;

import com.polytech.polytech.entity.Coordonnees;
import com.polytech.polytech.error.TreeNotFoundException;
import com.polytech.polytech.repository.CoordonneesRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.exception.BadRequestException;

import java.util.List;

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
<<<<<<< HEAD
        return coordonneesRepository.findById(id).orElseThrow(() -> new TreeNotFoundException("Coordonnees " + id + " introuvables"));
=======
        return coordonneesRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Coordonnées introuvables avec l'id " + id));
>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
    }

    public List<Coordonnees> FindAllCoordonnees()
    {
        return coordonneesRepository.findAll();
    }

    public Coordonnees UpdateCoordonnees(Long id, Coordonnees coordonnees)
    {
<<<<<<< HEAD
        if(id.equals(coordonnees.getId()))
        {
            Optional<Coordonnees> oldCoordonnees = coordonneesRepository.findById(id);
            coordonneesRepository.delete(oldCoordonnees.orElseThrow((() -> new TreeNotFoundException("Coordonnees " + id + " introuvables"))));
            coordonneesRepository.save(coordonnees);
        }
=======
        Coordonnees existing = FindCoordonnees(id);   // lance NotFoundException si absent
        existing.setLatitude(coordonnees.getLatitude());
        existing.setLongitude(coordonnees.getLongitude());
        existing.setVelo(coordonnees.getVelo());
        return coordonneesRepository.save(existing);
>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
    }
}
