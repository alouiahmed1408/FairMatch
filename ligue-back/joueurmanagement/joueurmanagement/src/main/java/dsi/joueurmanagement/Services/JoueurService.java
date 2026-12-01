package dsi.joueurmanagement.Services;

import dsi.joueurmanagement.entities.Joueur;
import dsi.joueurmanagement.repositories.JoueurRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JoueurService implements IJoueurService{
    @Autowired
    JoueurRepo joueurRepo;
    @Override
    public List<Joueur> findAll() {
        return joueurRepo.findAll();
    }

    @Override
    public List<Joueur> findByEquipeId(Integer equipeId) {
        return joueurRepo.findByEquipeId(equipeId);
    }

    @Override
    public List<Joueur> findByNomJoueurAndPrenomJoueur(String nom, String prenom) {
        return joueurRepo.findByNomJoueurAndPrenomJoueur(nom,prenom);
    }

    @Override
    public Joueur findByIdJoueur(Integer id) {
        return joueurRepo.findByIdJoueur(id);
    }

    @Override
    public boolean addJoueur(Joueur joueur) {
        joueurRepo.save(joueur);
        return true;
    }

    @Override
    public Joueur updateJoueur(int code,Joueur joueur) {
        Joueur j=findByIdJoueur(code);
        j.setNomJoueur(joueur.getNomJoueur());
        j.setPrenomJoueur(joueur.getPrenomJoueur());
        j.setEquipeId(joueur.getEquipeId());
        j.setSuspendu(joueur.isSuspendu());
        j.setNbCartonsJaunnes(joueur.getNbCartonsJaunnes());
        j.setNbCartonsRouges(joueur.getNbCartonsRouges());
        return joueurRepo.save(j);
    }

    @Override
    public boolean deleteJoueur(int id) {
        if(joueurRepo.existsById(id)){
            joueurRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateCartonsJaunes(int code, int nbcj) {
        Joueur j=findByIdJoueur(code);
        j.setNbCartonsJaunnes(nbcj);
         joueurRepo.save(j);
        return true;
    }

    @Override
    public boolean updateCartonsRouges(int code, int nbcr) {
        Joueur j=findByIdJoueur(code);
        j.setNbCartonsRouges(nbcr);
        joueurRepo.save(j);
        return true;
    }
}
