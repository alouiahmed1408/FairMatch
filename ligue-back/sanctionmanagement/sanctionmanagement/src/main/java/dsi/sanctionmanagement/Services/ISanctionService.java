package dsi.sanctionmanagement.Services;

import dsi.sanctionmanagement.entities.Sanction;

import java.util.List;

public interface ISanctionService {
    public List<Sanction> findByJoueur(int joueur);
    public List<Sanction> findByMatche(int matche);
    public Sanction findById(int idSanction);
    public List<Sanction> findAllSanctions();
    public boolean addSanction(Sanction sanction);
    public boolean updateSanction(int id,Sanction sanction);
    public boolean deleteSanction(int id);
}
