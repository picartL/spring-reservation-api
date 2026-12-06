package com.polytech.polytech.controller;

import com.polytech.polytech.dto.UtilisateurLoguerResponseDTO;
import com.polytech.polytech.dto.UtilisateurRequestDTO;
import com.polytech.polytech.dto.UtilisateurResponseDTO;
import com.polytech.polytech.service.UtilisateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@CrossOrigin(origins = "*")
public class ControllerUtilisateur
{
    private final UtilisateurService utilisateurService;

    public ControllerUtilisateur(UtilisateurService utilisateurService)
    {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping
    public ResponseEntity<List<UtilisateurResponseDTO>> getAll()
    {
        return ResponseEntity.ok(utilisateurService.FindAllUtilisateur());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> getById(@PathVariable Long id)
    {
        return ResponseEntity.ok(utilisateurService.FindUtilisateur(id));
    }

    @GetMapping("/loguer/{id}")
    public ResponseEntity<UtilisateurLoguerResponseDTO> getLoguerById(@PathVariable Long id)
    {
        return ResponseEntity.ok(utilisateurService.FindUtilisateurLoguer(id));
    }

    @PostMapping
    public ResponseEntity<UtilisateurResponseDTO> create(@RequestBody UtilisateurRequestDTO dto)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(utilisateurService.addUtilisateur(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> update(@PathVariable Long id, @RequestBody UtilisateurRequestDTO dto)
    {
        return ResponseEntity.ok(utilisateurService.UpdateUtilisateur(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        utilisateurService.deleteUtilisateur(id);
        return ResponseEntity.noContent().build();
    }
}
