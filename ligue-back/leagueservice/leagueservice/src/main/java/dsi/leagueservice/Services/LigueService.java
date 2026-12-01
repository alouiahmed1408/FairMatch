package dsi.leagueservice.Services;

import dsi.leagueservice.entities.Ligue;
import dsi.leagueservice.repositories.LigueRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LigueService implements ILigueService {
    @Autowired
    LigueRepo ligueRepo;
    @Override
    public List<Ligue> selectAll() {
        return ligueRepo.findAll();
    }

    @Override
    public List<Ligue> findAllByNom(String nom) {
        return ligueRepo.findByName(nom);
    }

    @Override
    public Ligue findById(int id) {
        return ligueRepo.findById(id);
    }

    @Override
    public boolean addLigue(Ligue ligue) {
        ligueRepo.save(ligue);
        return true;
    }



    @Override
    public Ligue updateLigue(int code,Ligue ligue) {
        Ligue l=findById(code);
        l.setName(ligue.getName());
        l.setSaison(ligue.getSaison());
        return ligueRepo.save(l);
    }

    @Override
    public boolean deleteLigue(int code) {
        if(ligueRepo.existsById(code)){
            ligueRepo.deleteById(code);
            return true;
        }
        return false;
    }

    @Override
    public List<Ligue> findAllBySaison(String saison) {
        return ligueRepo.findBySaison(saison);
    }
}
