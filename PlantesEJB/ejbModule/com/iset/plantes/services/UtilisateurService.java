package com.iset.plantes.services;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.*;
import com.iset.plantes.entities.Utilisateur;

@Stateless
public class UtilisateurService implements UtilisateurRemote {

    @PersistenceContext(unitName = "PlantesEJB")
    private EntityManager em;

    @Override
    public void addUtilisateur(Utilisateur u) {
        em.persist(u);
    }

    @Override
    public Utilisateur findById(Long id) {
        return em.find(Utilisateur.class, id);
    }

    @Override
    public void updateUtilisateur(Utilisateur u) {
        em.merge(u);
    }

    @Override
    public void deleteUtilisateur(Utilisateur u) {
        em.remove(em.merge(u));
    }

    @Override
    public List<Utilisateur> findAll() {
        return em.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class)
                 .getResultList();
    }
}