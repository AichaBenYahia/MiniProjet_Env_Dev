package com.iset.plantes.services;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.*;
import com.iset.plantes.entities.Plante;

@Stateless
public class PlanteService implements PlanteRemote {

    @PersistenceContext(unitName = "PlantesEJB")
    private EntityManager em;

    @Override
    public void addPlante(Plante p) {
        em.persist(p);
    }

    @Override
    public Plante findById(Long id) {
        return em.find(Plante.class, id);
    }

    @Override
    public void updatePlante(Plante p) {
        em.merge(p);
    }

    @Override
    public void deletePlante(Plante p) {
        em.remove(em.merge(p));
    }

    @Override
    public List<Plante> findAll() {
        return em.createQuery("SELECT p FROM Plante p", Plante.class)
                 .getResultList();
    }
}