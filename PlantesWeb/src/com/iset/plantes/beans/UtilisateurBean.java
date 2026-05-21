package com.iset.plantes.beans;

import java.io.Serializable;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.*;
import com.iset.plantes.entities.Utilisateur;
import com.iset.plantes.services.UtilisateurRemote;

@ManagedBean(name = "utilisateurBean")
@SessionScoped
public class UtilisateurBean implements Serializable {

    @EJB
    private UtilisateurRemote utilisateurService;

    private Utilisateur utilisateur = new Utilisateur();
    private List<Utilisateur> utilisateurs;

    public String ajouter() {
        utilisateurService.addUtilisateur(utilisateur);
        utilisateur = new Utilisateur();
        return "listUtilisateurs?faces-redirect=true";
    }

    public String prepareModifier(Utilisateur u) {
        this.utilisateur = u;
        return "modifierUtilisateur?faces-redirect=true";
    }

    public String modifier() {
        utilisateurService.updateUtilisateur(utilisateur);
        utilisateur = new Utilisateur();
        return "listUtilisateurs?faces-redirect=true";
    }

    public String supprimer(Utilisateur u) {
        utilisateurService.deleteUtilisateur(u);
        return "listUtilisateurs?faces-redirect=true";
    }

    public List<Utilisateur> getUtilisateurs() {
        utilisateurs = utilisateurService.findAll();
        return utilisateurs;
    }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }
}