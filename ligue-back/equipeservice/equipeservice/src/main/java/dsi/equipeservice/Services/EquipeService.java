package dsi.equipeservice.Services;

import dsi.equipeservice.entities.Equipe;
import dsi.equipeservice.repositories.EquipeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipeService implements IEquipeService{
    @Autowired
    EquipeRepo equipeRepo;
    @Override
    public List<Equipe> findAll() {
        return equipeRepo.findAll();
    }

    @Override
    public List<Equipe> findByName(String name) {
        return equipeRepo.findByNom(name);
    }

    @Override
    public List<Equipe> findByVille(String ville) {
        return equipeRepo.findByVille(ville);
    }

    @Override
    public Equipe findById(int id) {
        return equipeRepo.findById(id);
    }

    @Override
    public List<Equipe> findByIdLigue(int idLigue) {
        return equipeRepo.findByIdLigue(idLigue);
    }

    @Override
    public boolean add(Equipe equipe) {

        equipeRepo.save(equipe);
        return true;
    }

    @Override
    public Equipe updateEquipe(int code,Equipe equipe) {
        Equipe eq= equipeRepo.findById(code);
        eq.setNom(equipe.getNom());
        eq.setVille(equipe.getVille());
        eq.setIdLigue(equipe.getIdLigue());

        return equipeRepo.save(eq);
    }

    @Override
    public boolean deleteEquipe(int code) {
        if(equipeRepo.existsById(code)){
            equipeRepo.deleteById(code);
            return true;
        }
        return false;
    }
}
