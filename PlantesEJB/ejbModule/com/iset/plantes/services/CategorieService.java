package com.iset.plantes.services;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.*;
import com.iset.plantes.entities.Categorie;

@Stateless
public class CategorieService implements CategorieRemote {

    @PersistenceContext(unitName = "PlantesEJB")
    private EntityManager em;

    @Override
    public void addCategorie(Categorie c) {
        em.persist(c);
    }

    @Override
    public Categorie findById(Long id) {
        return em.find(Categorie.class, id);
    }

    @Override
    public void updateCategorie(Categorie c) {
        em.merge(c);
    }

    @Override
    public void deleteCategorie(Categorie c) {
        em.remove(em.merge(c));
    }

    @Override
    public List<Categorie> findAll() {
        return em.createQuery("SELECT c FROM Categorie c", Categorie.class)
                 .getResultList();
    }
}