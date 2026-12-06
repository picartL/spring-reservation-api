
package com.polytech.polytech.controller;

import com.polytech.polytech.dto.*;
import com.polytech.polytech.entity.*;
import com.polytech.polytech.mapper.*;
import com.polytech.polytech.service.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.polytech.polytech.exception.BadRequestException;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GestionController {

    private final VeloService veloService;
    private final ReservationService reservationService;
    private final CoordonneesService coordonneesService;



    public GestionController(VeloService veloService, ReservationService reservationService, CoordonneesService coordonneesService, VeloMapper veloMapper, ReservationMapper reservationMapper, CoordonneesMapper coordonneesMapper)
    {
        this.veloService = veloService;
        this.reservationService = reservationService;
        this.coordonneesService = coordonneesService;


    }

    // ==================== VELO ====================

    @GetMapping("/velos")
    public ResponseEntity<List<VeloDTO>> getAllVelos()
    {
        return ResponseEntity.ok(veloService.FindAllVelo());
    }

    @GetMapping("/velos/{id}")
    public ResponseEntity<VeloDTO> getVeloById(@PathVariable Long id)
    {
        return ResponseEntity.ok(veloService.FindVelo(id));
    }

    @PostMapping("/velos")
    public ResponseEntity<VeloDTO> createVelo(@RequestBody VeloDTO dto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(veloService.addVelo(dto));
    }

    @PutMapping("/velos/{id}")
    public ResponseEntity<VeloDTO> updateVelo(@PathVariable Long id, @RequestBody VeloDTO dto)
    {
        return ResponseEntity.ok(veloService.UpdateVelo(id, dto));
    }

    @DeleteMapping("/velos/{id}")
    public ResponseEntity<Void> deleteVelo(@PathVariable Long id)
    {
        veloService.deleteVelo(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== RESERVATION ====================

    @GetMapping("/reservations")
    public ResponseEntity<List<ReservationResponseDTO>> getAllReservations()
    {
        return ResponseEntity.ok(reservationService.FindAllReservation());
    }

    @GetMapping("/reservations/{id}")
    public ResponseEntity<ReservationResponseDTO> getReservationById(@PathVariable Long id)
    {
        return ResponseEntity.ok(reservationService.FindReservation(id));
    }

    @PostMapping("/reservations")
    public ResponseEntity<ReservationResponseDTO> createReservation(@RequestBody ReservationRequestDTO dto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.addReservation(dto));
    }

    @PutMapping("/reservations/{id}")
    public ResponseEntity<ReservationResponseDTO> updateReservation(@PathVariable Long id, @RequestBody ReservationRequestDTO dto)
    {
        return ResponseEntity.ok(reservationService.UpdateReservation(id, dto));
    }

    @DeleteMapping("/reservations/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id)
    {
        reservationService.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== COORDONNEES ====================

    @GetMapping("/coordonnees")
    public ResponseEntity<List<CoordonneesDTO>> getAllCoordonnees()
    {
        return ResponseEntity.ok(coordonneesService.FindAllCoordonnees());
    }

    @GetMapping("/coordonnees/{id}")
    public ResponseEntity<CoordonneesDTO> getCoordonneesById(@PathVariable Long id)
    {
        return ResponseEntity.ok(coordonneesService.FindCoordonnees(id));
    }

    @PostMapping("/coordonnees")
    public ResponseEntity<CoordonneesDTO> createCoordonnees(@RequestBody CoordonneesDTO dto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(coordonneesService.addCoordonnees(dto));
    }

    @PutMapping("/coordonnees/{id}")
    public ResponseEntity<CoordonneesDTO> updateCoordonnees(@PathVariable Long id, @RequestBody CoordonneesDTO dto)
    {
        return ResponseEntity.ok(coordonneesService.UpdateCoordonnees(id, dto));
    }

    @DeleteMapping("/coordonnees/{id}")
    public ResponseEntity<Void> deleteCoordonnees(@PathVariable Long id)
    {
        coordonneesService.deleteCoordonnees(id);
        return ResponseEntity.noContent().build();
    }
}
