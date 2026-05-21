package com.iset.plantes.services;

import java.util.List;
import javax.ejb.Remote;
import com.iset.plantes.entities.Utilisateur;

@Remote
public interface UtilisateurRemote {
    void addUtilisateur(Utilisateur u);
    Utilisateur findById(Long id);
    void updateUtilisateur(Utilisateur u);
    void deleteUtilisateur(Utilisateur u);
    List<Utilisateur> findAll();
}