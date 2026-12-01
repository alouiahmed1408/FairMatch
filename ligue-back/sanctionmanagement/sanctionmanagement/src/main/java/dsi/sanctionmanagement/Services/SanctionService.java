package dsi.sanctionmanagement.Services;

import dsi.sanctionmanagement.entities.Sanction;
import dsi.sanctionmanagement.repositories.SanctionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SanctionService implements ISanctionService{
    @Autowired
    SanctionRepo  sanctionRepo;

    @Override
    public List<Sanction> findByJoueur(int idJoueur) {
        return sanctionRepo.findByIdJoueur(idJoueur);
    }

    @Override
    public List<Sanction> findByMatche(int idMatche) {
        return sanctionRepo.findByIdMatche(idMatche);
    }

    @Override
    public Sanction findById(int idSanction) {
        return sanctionRepo.findById(idSanction);
    }

    @Override
    public List<Sanction> findAllSanctions() {
        return sanctionRepo.findAll();
    }

    @Override
    public boolean addSanction(Sanction sanction) {
        if(sanctionRepo.existsById(sanction.getIdSanction())){
            return false;
        }
        sanctionRepo.save(sanction);
        return true;
    }

    @Override
    public boolean updateSanction(int id,Sanction sanction) {
        if(!sanctionRepo.existsById(id)){
            return false;
        }
        Sanction sanction1 = sanctionRepo.findById(id);
        sanction1.setSanctionDate(sanction.getSanctionDate());
        sanction1.setSanctionDescription(sanction.getSanctionDescription());
        sanction1.setSanctionType(sanction.getSanctionType());
        sanction1.setSanctionDuree(sanction.getSanctionDuree());
        sanction1.setIdJoueur(sanction.getIdJoueur());
        sanction1.setIdMatche(sanction.getIdMatche());
        sanctionRepo.save(sanction1);
        return true;
    }

    @Override
    public boolean deleteSanction(int id) {
        if(!sanctionRepo.existsById(id)){
            return false;
        }
        sanctionRepo.deleteById(id);
        return true;
    }
}
