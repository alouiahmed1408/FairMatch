package dsi.matchmanagement.Services;

import dsi.matchmanagement.entities.Match;
import dsi.matchmanagement.repositories.MatchRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService implements IMatchService{
    @Autowired
    MatchRepo matchRepo;

    @Override
    public List<Match> getAllMatches() {
        return matchRepo.findAll();
    }

    @Override
    public List<Match> getMatchByEquipe1Id(int id) {
        return matchRepo.getMatchByEquipe1Id(id);
    }

    @Override
    public List<Match> getMatchByEquipe2Id(int id) {
        return matchRepo.getMatchByEquipe2Id(id);
    }

    @Override
    public Match getOneMatch(int id) {
        return matchRepo.getMatchByIdMatch(id);
    }

    @Override
    public boolean addMatch(Match match) {
        if (!matchRepo.existsById(match.getIdMatch())){
            return false;
        }
        matchRepo.save(match);
        return true;
    }

    @Override
    public boolean updateMatch(int id,Match match) {
        if (matchRepo.existsById(id)){
            Match match1 = matchRepo.getMatchByIdMatch(id);
            match1.setDate(match.getDate());
            match1.setScore(match.getScore());
            match1.setEquipe1Id(match.getEquipe1Id());
            match1.setEquipe2Id(match.getEquipe2Id());
            matchRepo.save(match1);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteMatch(int id) {
        if (!matchRepo.existsById(id)){
            return false;
        }
        matchRepo.deleteById(id);
        return true;
    }
}
