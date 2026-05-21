package com.iset.plantes.services;

import java.util.List;
import javax.ejb.Remote;
import com.iset.plantes.entities.Categorie;

@Remote
public interface CategorieRemote {
    void addCategorie(Categorie c);
    Categorie findById(Long id);
    void updateCategorie(Categorie c);
    void deleteCategorie(Categorie c);
    List<Categorie> findAll();
}