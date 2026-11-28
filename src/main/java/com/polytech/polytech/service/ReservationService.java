package com.polytech.polytech.service;

import com.polytech.polytech.entity.Reservation;
import com.polytech.polytech.error.TreeNotFoundException;
import com.polytech.polytech.repository.ReservationRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.polytech.polytech.exception.NotFoundException;
import com.polytech.polytech.exception.BadRequestException;

import java.util.List;


@Service
@Transactional
public class ReservationService
{
    private final ReservationRepository reservationRepository;

    @Autowired
    public ReservationService(ReservationRepository reservationRepository)
    {
        this.reservationRepository = reservationRepository;
    }

    public Reservation addReservation(Reservation reservation)
    {
        verifierDates(reservation);
        return reservationRepository.save(reservation);
    }

    public void deleteReservation(Reservation reservation)
    {
        reservationRepository.delete(reservation);
    }

    public Reservation FindReservation(Long id)
    {
<<<<<<< HEAD
        return reservationRepository.findById(id).orElseThrow(() -> new TreeNotFoundException("Reservation " + id + " introuvable"));
=======
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Réservation introuvable avec l'id " + id));
>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
    }

    public List<Reservation> FindAllReservation()
    {
        return reservationRepository.findAll();
    }

    public Reservation UpdateReservation(Long id, Reservation reservation)
    {
        verifierDates(reservation);
        Reservation existing = FindReservation(id);   // lance NotFoundException si absent
        existing.setReservation(reservation.getReservation());
        existing.setDate_debut(reservation.getDate_debut());
        existing.setDate_fin(reservation.getDate_fin());
        existing.setUtilisateur(reservation.getUtilisateur());
        existing.setVelo(reservation.getVelo());
        return reservationRepository.save(existing);
    }

    // Règle métier : les dates doivent être présentes et cohérentes
    private void verifierDates(Reservation reservation)
    {
        if (reservation.getDate_debut() == null || reservation.getDate_fin() == null)
        {
<<<<<<< HEAD
            Optional<Reservation> oldReservation = reservationRepository.findById(id);
            reservationRepository.delete(oldReservation.orElseThrow((() -> new TreeNotFoundException("Reservation " + id + " introuvable"))));
            reservationRepository.save(reservation);
=======
            throw new BadRequestException("Les dates de début et de fin sont obligatoires");
        }
        if (reservation.getDate_fin().isBefore(reservation.getDate_debut()))
        {
            throw new BadRequestException("La date de fin doit être après la date de début");
>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
        }
    }
}
