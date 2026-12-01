package dsi.leagueservice.repositories;

import dsi.leagueservice.entities.Ligue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LigueRepo extends JpaRepository<Ligue,Integer> {
    public List<Ligue> findByName(String nom);
    public Ligue findById(int id);
    public List<Ligue> findBySaison(String saison);
}
