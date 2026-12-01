package dsi.matchmanagement.repositories;

import dsi.matchmanagement.entities.Match;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchRepo extends JpaRepository<Match, Integer> {

    public Match getMatchByIdMatch(int id);
    public List<Match> getMatchByEquipe1Id(int id);
    public List<Match> getMatchByEquipe2Id(int id);
}
