
package com.polytech.polytech.controller;

import com.polytech.polytech.dto.UtilisateurDTO;
import com.polytech.polytech.dto.UtilisateurLoguerDTO;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.mapper.UtilisateurLoguerMapper;
import com.polytech.polytech.mapper.UtilisateurMapper;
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
    private final UtilisateurMapper utilisateurMapper;
    private final UtilisateurLoguerMapper utilisateurLoguerMapper;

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
    public ResponseEntity<UtilisateurDTO> getById(@PathVariable Long id)
    {
        Utilisateur utilisateur = utilisateurService.FindUtilisateur(id);
        return ResponseEntity.ok(utilisateurMapper.toDTO(utilisateur));
    }

    @GetMapping("/loguer/{id}")
    public ResponseEntity<UtilisateurLoguerDTO> getLoguerById(@PathVariable Long id)
    {
        Utilisateur utilisateur = utilisateurService.FindUtilisateur(id);
        return ResponseEntity.ok(utilisateurLoguerMapper.toDTO(utilisateur));
    }

    @PostMapping
    public ResponseEntity<UtilisateurDTO> create(@RequestBody UtilisateurDTO utilisateurDTO)
    {
        Utilisateur utilisateur = utilisateurMapper.toEntity(utilisateurDTO);
        utilisateur.setId(null);
        Utilisateur saved = utilisateurService.addUtilisateur(utilisateur);
        return ResponseEntity.status(HttpStatus.CREATED).body(utilisateurMapper.toDTO(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurDTO> update(@PathVariable Long id, @RequestBody UtilisateurDTO utilisateurDTO)
    {
        Utilisateur utilisateur = utilisateurMapper.toEntity(utilisateurDTO);
        utilisateur.setId(id);
        utilisateurService.UpdateUtilisateur(id, utilisateur);
        return ResponseEntity.ok(utilisateurMapper.toDTO(utilisateurService.FindUtilisateur(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        Utilisateur utilisateur = utilisateurService.FindUtilisateur(id);
        utilisateurService.deleteUtilisateur(utilisateur);
        return ResponseEntity.noContent().build();
    }
}
