package dsi.matchmanagement.Services;

import dsi.matchmanagement.entities.Match;

import java.util.List;

public interface IMatchService {
    public List<Match> getAllMatches();
    public List<Match> getMatchByEquipe1Id(int id);
    public List<Match> getMatchByEquipe2Id(int id);
    public Match getOneMatch(int id);
    public boolean addMatch(Match match);
    public boolean updateMatch(int id,Match match);
    public boolean deleteMatch(int id);
}
