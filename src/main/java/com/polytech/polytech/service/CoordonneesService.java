package com.polytech.polytech.service;


import com.polytech.polytech.dto.CoordonneesDTO;
import com.polytech.polytech.entity.Coordonnees;
import com.polytech.polytech.entity.Velo;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.mapper.CoordonneesMapper;
import com.polytech.polytech.repository.CoordonneesRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class CoordonneesService
{
    private final CoordonneesRepository coordonneesRepository;
    private final CoordonneesMapper coordonneesMapper;
    private final VeloService veloService;

    public CoordonneesService(CoordonneesRepository coordonneesRepository,
                              CoordonneesMapper coordonneesMapper,
                              VeloService veloService)
    {
        this.coordonneesRepository = coordonneesRepository;
        this.coordonneesMapper = coordonneesMapper;
        this.veloService = veloService;
    }

    public CoordonneesDTO addCoordonnees(CoordonneesDTO dto)
    {
        Coordonnees saved = coordonneesRepository.save(coordonneesMapper.toEntity(dto, chargerVelo(dto)));
        return coordonneesMapper.toDTO(saved);
    }

    public CoordonneesDTO FindCoordonnees(Long id)
    {
        return coordonneesMapper.toDTO(findEntity(id));
    }

    public List<CoordonneesDTO> FindAllCoordonnees()
    {
        return coordonneesRepository.findAll().stream().map(coordonneesMapper::toDTO).toList();
    }

    public CoordonneesDTO UpdateCoordonnees(Long id, CoordonneesDTO dto)
    {
        Coordonnees existing = findEntity(id);   // lance NotFoundException si absent
        existing.setLatitude(dto.latitude());
        existing.setLongitude(dto.longitude());
        existing.setVelo(chargerVelo(dto));
        return coordonneesMapper.toDTO(coordonneesRepository.save(existing));
    }

    public void deleteCoordonnees(Long id)
    {
        coordonneesRepository.delete(findEntity(id));
    }

    private Coordonnees findEntity(Long id)
    {
        return coordonneesRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Coordonnées introuvables avec l'id " + id));
    }

    // le vélo est facultatif : sans veloId, la coordonnée n'est rattachée à aucun vélo
    private Velo chargerVelo(CoordonneesDTO dto)
    {
        return dto.veloId() == null ? null : veloService.findEntity(dto.veloId());
    }
}