package com.polytech.polytech.service;

import com.polytech.polytech.dto.VeloDTO;
import com.polytech.polytech.entity.Velo;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.mapper.VeloMapper;
import com.polytech.polytech.repository.VeloRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class VeloService
{
    private final VeloRepository veloRepository;
    private final VeloMapper veloMapper;

    public VeloService(VeloRepository veloRepository, VeloMapper veloMapper)
    {
        this.veloRepository = veloRepository;
        this.veloMapper = veloMapper;
    }

    public VeloDTO addVelo(VeloDTO dto)
    {
        Velo saved = veloRepository.save(veloMapper.toEntity(dto));
        return veloMapper.toDTO(saved);
    }

    public VeloDTO FindVelo(Long id)
    {
        return veloMapper.toDTO(findEntity(id));
    }

    public List<VeloDTO> FindAllVelo()
    {
        return veloRepository.findAll().stream().map(veloMapper::toDTO).toList();
    }

    public VeloDTO UpdateVelo(Long id, VeloDTO dto)
    {
        Velo existing = findEntity(id);   // lance NotFoundException si le vélo n'existe pas
        existing.setNom(dto.nom());
        existing.setQuantite(dto.quantite());
        existing.setDescription(dto.description());
        return veloMapper.toDTO(veloRepository.save(existing));
    }

    public void deleteVelo(Long id)
    {
        veloRepository.delete(findEntity(id));
    }

    // renvoie l'entité : réservé aux autres services (ReservationService, CoordonneesService)
    public Velo findEntity(Long id)
    {
        return veloRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vélo introuvable avec l'id " + id));
    }
}