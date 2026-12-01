package dsi.joueurmanagement.repositories;

import dsi.joueurmanagement.entities.Joueur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JoueurRepo extends JpaRepository<Joueur, Integer> {
    public Joueur findByIdJoueur(int id);
    public List<Joueur> findByNomJoueurAndPrenomJoueur(String nom,String prenom);
    public List<Joueur> findByEquipeId(Integer equipeId);
}
