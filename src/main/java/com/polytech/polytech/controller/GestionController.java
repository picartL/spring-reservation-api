
package com.polytech.polytech.controller;

import com.polytech.polytech.dto.*;
import com.polytech.polytech.entity.*;
import com.polytech.polytech.mapper.*;
import com.polytech.polytech.service.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
        return veloService.FindVelo(id).map(velo -> ResponseEntity.ok(veloMapper.toDTO(velo))).orElse(ResponseEntity.notFound().build());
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
        if (!id.equals(veloDTO.id()))
        {
            return ResponseEntity.badRequest().build();
        }
        try {
            Velo velo = veloMapper.toEntity(veloDTO);
            veloService.UpdateVelo(id, velo);
            return veloService.FindVelo(id).map(v -> ResponseEntity.ok(veloMapper.toDTO(v))).orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e)
        {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/velos/{id}")
    public ResponseEntity<Void> deleteVelo(@PathVariable Long id)
    {
        return veloService.FindVelo(id).map(velo -> {
            veloService.deleteVelo(velo);
            return ResponseEntity.noContent().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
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
        return reservationService.FindReservation(id).map(reservation -> ResponseEntity.ok(reservationMapper.toDTO(reservation))).orElse(ResponseEntity.notFound().build());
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
        if (!id.equals(reservationDTO.id()))
        {
            return ResponseEntity.badRequest().build();
        }
        try {
            Reservation reservation = reservationMapper.toEntity(reservationDTO);
            reservationService.UpdateReservation(id, reservation);
            return reservationService.FindReservation(id).map(r -> ResponseEntity.ok(reservationMapper.toDTO(r))).orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/reservations/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id)
    {
        return reservationService.FindReservation(id).map(
                reservation -> { reservationService.deleteReservation(reservation);
                    return ResponseEntity.noContent().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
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
        return coordonneesService.FindCoordonnees(id).map(c -> ResponseEntity.ok(coordonneesMapper.toDTO(c))).orElse(ResponseEntity.notFound().build());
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

        if (!id.equals(coordonneesDTO.id()))
        {
            return ResponseEntity.badRequest().build();
        }
        try {
            Coordonnees coordonnees = coordonneesMapper.toEntity(coordonneesDTO);
            coordonneesService.UpdateCoordonnees(id, coordonnees);
            return coordonneesService.FindCoordonnees(id).map(c -> ResponseEntity.ok(coordonneesMapper.toDTO(c))).orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/coordonnees/{id}")
    public ResponseEntity<Void> deleteCoordonnees(@PathVariable Long id)
    {
        return coordonneesService.FindCoordonnees(id).map(
                coordonnees -> {
                    coordonneesService.deleteCoordonnees(coordonnees);
                    return ResponseEntity.noContent().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
