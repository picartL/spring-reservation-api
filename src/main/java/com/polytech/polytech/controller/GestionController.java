
package com.polytech.polytech.controller;

import com.polytech.polytech.dto.*;
import com.polytech.polytech.entity.*;
import com.polytech.polytech.mapper.*;
import com.polytech.polytech.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
<<<<<<< HEAD
=======
import com.polytech.polytech.exception.BadRequestException;

>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GestionController {

    private final VeloService veloService;
    private final ReservationService reservationService;
    private final CoordonneesService coordonneesService;
    private final VeloMapper veloMapper;
    private final ReservationMapper reservationMapper;
    private final CoordonneesMapper coordonneesMapper;

    public GestionController(VeloService veloService, ReservationService reservationService, CoordonneesService coordonneesService, VeloMapper veloMapper, ReservationMapper reservationMapper, CoordonneesMapper coordonneesMapper)
    {
        this.veloService = veloService;
        this.reservationService = reservationService;
        this.coordonneesService = coordonneesService;
        this.veloMapper = veloMapper;
        this.reservationMapper = reservationMapper;
        this.coordonneesMapper = coordonneesMapper;
    }

    // ==================== VELO ====================

    @GetMapping("/velos")
    public List<VeloDTO> getAllVelos()
    {
        return veloService.FindAllVelo().stream().map(veloMapper::toDTO).toList();
    }

    @GetMapping("/velos/{id}")
    public ResponseEntity<VeloDTO> getVeloById(@PathVariable Long id)
    {
        Velo velo = veloService.FindVelo(id);
        return ResponseEntity.ok(veloMapper.toDTO(velo));
    }

    @PostMapping("/velos")
    public ResponseEntity<VeloDTO> createVelo(@RequestBody VeloDTO veloDTO)
    {
        Velo velo = veloMapper.toEntity(veloDTO);
        velo.setId(null);
        Velo saved = veloService.addVelo(velo);
        return ResponseEntity.status(HttpStatus.CREATED).body(veloMapper.toDTO(saved));
    }

    @PutMapping("/velos/{id}")
    public ResponseEntity<VeloDTO> updateVelo(@PathVariable Long id, @RequestBody VeloDTO veloDTO)
    {
<<<<<<< HEAD
        if (!id.equals(veloDTO.id()))
        {
            return ResponseEntity.badRequest().build();
        }
        Velo velo = veloMapper.toEntity(veloDTO);
        veloService.UpdateVelo(id, velo);
        return ResponseEntity.ok(veloMapper.toDTO(veloService.FindVelo(id)));
=======
        if (!id.equals(veloDTO.id())) {
            throw new BadRequestException(
                    "L'identifiant dans l'URL ne correspond pas à celui du DTO"
            );
        }
        Velo velo = veloMapper.toEntity(veloDTO);
        Velo updated = veloService.UpdateVelo(id, velo);
        return ResponseEntity.ok(veloMapper.toDTO(updated));
>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
    }

    @DeleteMapping("/velos/{id}")
    public ResponseEntity<Void> deleteVelo(@PathVariable Long id)
    {
        Velo velo = veloService.FindVelo(id);
        veloService.deleteVelo(velo);
        return ResponseEntity.noContent().build();
    }

    // ==================== RESERVATION ====================

    @GetMapping("/reservations")
    public List<ReservationDTO> getAllReservations()
    {
        return reservationService.FindAllReservation().stream().map(reservationMapper::toDTO).toList();
    }

    @GetMapping("/reservations/{id}")
    public ResponseEntity<ReservationDTO> getReservationById(@PathVariable Long id)
    {
        Reservation reservation = reservationService.FindReservation(id);
        return ResponseEntity.ok(reservationMapper.toDTO(reservation));
    }

    @PostMapping("/reservations")
    public ResponseEntity<ReservationDTO> createReservation(@RequestBody ReservationDTO reservationDTO)
    {
        Reservation reservation = reservationMapper.toEntity(reservationDTO);
        reservation.setId(null);
        Reservation saved = reservationService.addReservation(reservation);
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationMapper.toDTO(saved));
    }

    @PutMapping("/reservations/{id}")
    public ResponseEntity<ReservationDTO> updateReservation(@PathVariable Long id, @RequestBody ReservationDTO reservationDTO)
    {
<<<<<<< HEAD
        if (!id.equals(reservationDTO.id()))
        {
            return ResponseEntity.badRequest().build();
        }
        Reservation reservation = reservationMapper.toEntity(reservationDTO);
        reservationService.UpdateReservation(id, reservation);
        return ResponseEntity.ok(reservationMapper.toDTO(reservationService.FindReservation(id)));
=======
        if (!id.equals(reservationDTO.id())) {
            throw new BadRequestException(
                    "L'identifiant dans l'URL ne correspond pas à celui du DTO"
            );
        }
        Reservation reservation = reservationMapper.toEntity(reservationDTO);
        Reservation updated = reservationService.UpdateReservation(id, reservation);
        return ResponseEntity.ok(reservationMapper.toDTO(updated));
>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
    }

    @DeleteMapping("/reservations/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id)
    {
        Reservation reservation = reservationService.FindReservation(id);
        reservationService.deleteReservation(reservation);
        return ResponseEntity.noContent().build();
    }

    // ==================== COORDONNEES ====================

    @GetMapping("/coordonnees")
    public List<CoordonneesDTO> getAllCoordonnees()
    {
        return coordonneesService.FindAllCoordonnees().stream().map(coordonneesMapper::toDTO).toList();
    }

    @GetMapping("/coordonnees/{id}")
    public ResponseEntity<CoordonneesDTO> getCoordonneesById(@PathVariable Long id)
    {
        Coordonnees coordonnees = coordonneesService.FindCoordonnees(id);
        return ResponseEntity.ok(coordonneesMapper.toDTO(coordonnees));
    }

    @PostMapping("/coordonnees")
    public ResponseEntity<CoordonneesDTO> createCoordonnees(@RequestBody CoordonneesDTO coordonneesDTO)
    {
        Coordonnees coordonnees = coordonneesMapper.toEntity(coordonneesDTO);
        coordonnees.setId(null);
        Coordonnees saved = coordonneesService.addCoordonnees(coordonnees);
        return ResponseEntity.status(HttpStatus.CREATED).body(coordonneesMapper.toDTO(saved));
    }

    @PutMapping("/coordonnees/{id}")
    public ResponseEntity<CoordonneesDTO> updateCoordonnees(@PathVariable Long id, @RequestBody CoordonneesDTO coordonneesDTO)
    {
<<<<<<< HEAD
        if (!id.equals(coordonneesDTO.id()))
        {
            return ResponseEntity.badRequest().build();
        }
        Coordonnees coordonnees = coordonneesMapper.toEntity(coordonneesDTO);
        coordonneesService.UpdateCoordonnees(id, coordonnees);
        return ResponseEntity.ok(coordonneesMapper.toDTO(coordonneesService.FindCoordonnees(id)));
=======
        if (!id.equals(coordonneesDTO.id())) {
            throw new BadRequestException(
                    "L'identifiant dans l'URL ne correspond pas à celui du DTO"
            );
        }
        Coordonnees coordonnees = coordonneesMapper.toEntity(coordonneesDTO);
        Coordonnees updated = coordonneesService.UpdateCoordonnees(id, coordonnees);
        return ResponseEntity.ok(coordonneesMapper.toDTO(updated));
>>>>>>> a30672a (ajout des exeptions, et modification des controller et service)
    }

    @DeleteMapping("/coordonnees/{id}")
    public ResponseEntity<Void> deleteCoordonnees(@PathVariable Long id)
    {
        Coordonnees coordonnees = coordonneesService.FindCoordonnees(id);
        coordonneesService.deleteCoordonnees(coordonnees);
        return ResponseEntity.noContent().build();
    }
}
