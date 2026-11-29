package com.polytech.polytech.service;

import com.polytech.polytech.dto.ReservationRequestDTO;
import com.polytech.polytech.dto.ReservationResponseDTO;
import com.polytech.polytech.entity.Reservation;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.entity.Velo;
import com.polytech.polytech.exception.BadRequestException;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.mapper.ReservationMapper;
import com.polytech.polytech.repository.ReservationRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ReservationService
{
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final UtilisateurService utilisateurService;
    private final VeloService veloService;

    public ReservationService(ReservationRepository reservationRepository,
                              ReservationMapper reservationMapper,
                              UtilisateurService utilisateurService,
                              VeloService veloService)
    {
        this.reservationRepository = reservationRepository;
        this.reservationMapper = reservationMapper;
        this.utilisateurService = utilisateurService;
        this.veloService = veloService;
    }

    public ReservationResponseDTO addReservation(ReservationRequestDTO dto)
    {
        verifierDates(dto);
        Reservation reservation = reservationMapper.toEntity(dto, chargerUtilisateur(dto), chargerVelo(dto));
        return reservationMapper.toResponseDTO(reservationRepository.save(reservation));
    }

    public ReservationResponseDTO FindReservation(Long id)
    {
        return reservationMapper.toResponseDTO(findentity(id));
    }

    public List<ReservationResponseDTO> FindAllReservation()
    {
        return reservationRepository.findAll().stream().map(reservationMapper::toResponseDTO).toList();
    }

    public ReservationResponseDTO UpdateReservation(Long id, ReservationRequestDTO dto)
    {
        Reservation existing = findentity(id);   // lance NotFoundException si absent
        verifierDates(dto);

        existing.setReservation(dto.reservation());
        existing.setDate_debut(dto.date_debut());
        existing.setDate_fin(dto.date_fin());
        existing.setUtilisateur(chargerUtilisateur(dto));
        existing.setVelo(chargerVelo(dto));
        return reservationMapper.toResponseDTO(reservationRepository.save(existing));
    }

    public void deleteReservation(Long id)
    {
        reservationRepository.delete(findentity(id));
    }

    private Reservation findentity(Long id)
    {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Réservation introuvable avec l'id " + id));
    }

    private Utilisateur chargerUtilisateur(ReservationRequestDTO dto)
    {
        if (dto.utilisateurId() == null)
        {
            throw new BadRequestException("L'utilisateur est obligatoire");
        }
        return utilisateurService.findEntity(dto.utilisateurId());
    }

    private Velo chargerVelo(ReservationRequestDTO dto)
    {
        if (dto.veloId() == null)
        {
            throw new BadRequestException("Le vélo est obligatoire");
        }
        return veloService.findEntity(dto.veloId());   // renvoie encore l'entité tant que VeloService n'est pas refait
    }

    // Règle métier : les dates doivent être présentes et cohérentes
    private void verifierDates(ReservationRequestDTO dto)
    {
        if (dto.date_debut() == null || dto.date_fin() == null)
        {
            throw new BadRequestException("Les dates de début et de fin sont obligatoires");
        }
        if (dto.date_fin().isBefore(dto.date_debut()))
        {
            throw new BadRequestException("La date de fin doit être après la date de début");
        }
    }
}
