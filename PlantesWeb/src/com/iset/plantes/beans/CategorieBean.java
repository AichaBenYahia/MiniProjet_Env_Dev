package com.iset.plantes.beans;

import java.io.Serializable;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.*;
import com.iset.plantes.entities.Categorie;
import com.iset.plantes.services.CategorieRemote;

@ManagedBean(name = "categorieBean")
@SessionScoped
public class CategorieBean implements Serializable {

    @EJB
    private CategorieRemote categorieService;

    private Categorie categorie = new Categorie();
    private List<Categorie> categories;

    public String ajouter() {
        categorieService.addCategorie(categorie);
        categorie = new Categorie(); 
        return "listCategories?faces-redirect=true";
    }

    public String prepareModifier(Categorie c) {
        this.categorie = c;
        return "modifierCategorie?faces-redirect=true";
    }

    public String modifier() {
        categorieService.updateCategorie(categorie);
        categorie = new Categorie();
        return "listCategories?faces-redirect=true";
    }

    public String supprimer(Categorie c) {
        categorieService.deleteCategorie(c);
        return "listCategories?faces-redirect=true";
    }

    public List<Categorie> getCategories() {
        categories = categorieService.findAll();
        return categories;
    }

    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
}