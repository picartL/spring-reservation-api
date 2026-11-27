package com.polytech.polytech.controller;

import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.dto.UtilisateurLoguerDTO;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.mapper.UtilisateurLoguerMapper;
import com.polytech.polytech.mapper.UtilisateurMapper;
import com.polytech.polytech.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@CrossOrigin(origins = "*")
public class ControllerUtilisateur
{
    private final UtilisateurService utilisateurService;
    private final UtilisateurMapper utilisateurMapper;
    private final UtilisateurLoguerMapper utilisateurLoguerMapper;

    @Autowired
    public ControllerUtilisateur(UtilisateurService utilisateurService, UtilisateurMapper utilisateurMapper, UtilisateurLoguerMapper utilisateurLoguerMapper)
    {
        this.utilisateurService = utilisateurService;
        this.utilisateurMapper = utilisateurMapper;
        this.utilisateurLoguerMapper = utilisateurLoguerMapper;
    }

    @GetMapping
    public List<UtilisateurDTO> getAll()
    {
        return utilisateurService.FindAllUtilisateur().stream().map(utilisateurMapper::toDTO).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> getById(@PathVariable @NonNull Long id)
    {
        try {
            return ResponseEntity.ok(utilisateurMapper.toDTO(utilisateurService.FindUtilisateur(id)));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/loguer/{id}")
    public ResponseEntity<UtilisateurLoguerDTO> getLoguerById(@PathVariable Long id)
    {
        try {
            return ResponseEntity.ok(utilisateurLoguerMapper.toDTO(utilisateurService.FindUtilisateur(id)));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<UtilisateurDTO> create(@RequestBody UtilisateurDTO utilisateurDTO)
    {
        try
        {
            Utilisateur utilisateur = utilisateurMapper.toEntity(utilisateurDTO);
            utilisateur.setId(null);
            Utilisateur saved = utilisateurService.addUtilisateur(utilisateur);
            return ResponseEntity.status(HttpStatus.CREATED).body(utilisateurMapper.toDTO(saved));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> update(@PathVariable Long id, @RequestBody UtilisateurDTO utilisateurDTO)
    {
        try
        {
            Utilisateur utilisateur = utilisateurMapper.toEntity(utilisateurDTO);
            utilisateur.setId(id);
            utilisateurService.UpdateUtilisateur(id, utilisateur);
            return ResponseEntity.ok(utilisateurMapper.toDTO(utilisateurService.FindUtilisateur(id)));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        try
        {
            Utilisateur utilisateur = utilisateurService.FindUtilisateur(id);
            utilisateurService.deleteUtilisateur(utilisateur);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
