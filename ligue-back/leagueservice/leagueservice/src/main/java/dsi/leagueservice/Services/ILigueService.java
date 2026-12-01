package dsi.leagueservice.Services;

import dsi.leagueservice.entities.Ligue;

import java.time.LocalDate;
import java.util.List;

public interface ILigueService {
    public List<Ligue> selectAll();
    public List<Ligue> findAllByNom(String nom);
    public Ligue findById(int id);
    public boolean addLigue(Ligue ligue);
    public Ligue updateLigue(int code,Ligue ligue);
    public boolean deleteLigue(int code);
    public List<Ligue> findAllBySaison(String saison);
}
