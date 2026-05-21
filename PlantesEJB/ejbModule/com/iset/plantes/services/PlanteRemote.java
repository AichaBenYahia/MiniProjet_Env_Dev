package com.iset.plantes.services;

import java.util.List;
import javax.ejb.Remote;
import com.iset.plantes.entities.Plante;

@Remote
public interface PlanteRemote {
    void addPlante(Plante p);
    Plante findById(Long id);
    void updatePlante(Plante p);
    void deletePlante(Plante p);
    List<Plante> findAll();
}