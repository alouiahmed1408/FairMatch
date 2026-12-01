package dsi.joueurmanagement.Services;

import dsi.joueurmanagement.entities.Joueur;

import java.util.List;

public interface IJoueurService {
    public List<Joueur> findAll();
    public List<Joueur> findByEquipeId(Integer equipeId);
    public List<Joueur> findByNomJoueurAndPrenomJoueur(String nom,String prenom);
    public Joueur findByIdJoueur(Integer id);
    public boolean addJoueur(Joueur joueur);
    public Joueur updateJoueur(int code,Joueur joueur);
    public boolean deleteJoueur(int id);
    public boolean updateCartonsJaunes(int code,int nbcj);
    public boolean updateCartonsRouges(int code,int nbcr);
}
