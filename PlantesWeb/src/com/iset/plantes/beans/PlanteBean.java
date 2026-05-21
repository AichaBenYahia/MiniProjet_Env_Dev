package com.iset.plantes.beans;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.*;
import com.iset.plantes.entities.Categorie;
import com.iset.plantes.entities.Plante;
import com.iset.plantes.entities.Utilisateur;
import com.iset.plantes.services.CategorieRemote;
import com.iset.plantes.services.PlanteRemote;
import com.iset.plantes.services.UtilisateurRemote;

@ManagedBean(name = "planteBean")
@SessionScoped
public class PlanteBean implements Serializable {

    @EJB
    private PlanteRemote planteService;

    @EJB
    private CategorieRemote categorieService;

    @EJB
    private UtilisateurRemote utilisateurService;

    private Plante plante = new Plante();
    private List<Plante> plantes;
    private Long categorieId;
    private Long utilisateurId;

    public String ajouter() {
        plante.setDateAjout(LocalDate.now());
        if (categorieId != null)
            plante.setCategorie(categorieService.findById(categorieId));
        if (utilisateurId != null)
            plante.setUtilisateur(utilisateurService.findById(utilisateurId));
        planteService.addPlante(plante);
        plante = new Plante();
        return "listPlantes?faces-redirect=true";
    }

    public String prepareModifier(Plante p) {
        this.plante = p;
        if (p.getCategorie() != null)
            this.categorieId = p.getCategorie().getId();
        if (p.getUtilisateur() != null)
            this.utilisateurId = p.getUtilisateur().getId();
        return "modifierPlante?faces-redirect=true";
    }

    public String modifier() {
        if (categorieId != null)
            plante.setCategorie(categorieService.findById(categorieId));
        if (utilisateurId != null)
            plante.setUtilisateur(utilisateurService.findById(utilisateurId));
        planteService.updatePlante(plante);
        plante = new Plante();
        return "listPlantes?faces-redirect=true";
    }

    public String supprimer(Plante p) {
        planteService.deletePlante(p);
        return "listPlantes?faces-redirect=true";
    }

    public List<Plante> getPlantes() {
        plantes = planteService.findAll();
        return plantes;
    }

    public List<Categorie> getCategories() {
        return categorieService.findAll();
    }

    public List<Utilisateur> getUtilisateurs() {
        return utilisateurService.findAll();
    }

    public Plante getPlante() { return plante; }
    public void setPlante(Plante plante) { this.plante = plante; }
    public Long getCategorieId() { return categorieId; }
    public void setCategorieId(Long categorieId) { this.categorieId = categorieId; }
    public Long getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(Long utilisateurId) { this.utilisateurId = utilisateurId; }
}