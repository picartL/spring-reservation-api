package com.polytech.polytech.repository;

import com.polytech.polytech.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur,Long> {
    boolean existsByUsername(String username);
    boolean existsByMail(String mail);
    boolean existsByUsernameAndIdNot(String username, Long id);
    boolean existsByMailAndIdNot(String mail, Long id);
}
