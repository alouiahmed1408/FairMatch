package dsi.matchmanagement.controllers;


import dsi.matchmanagement.Services.MatchService;
import dsi.matchmanagement.entities.Match;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api4/matchs")
@CrossOrigin(origins = "*")
public class MatchController {
    @Autowired
    MatchService matchService;
    @GetMapping
    public List<Match> getAllMatches() {
        return matchService.getAllMatches();
    }
    @GetMapping("/{id}")
    public Match getMatchById(@PathVariable int id) {
        return matchService.getOneMatch(id);
    }
    @GetMapping("/equipe1/{id}")
    public List<Match> getMatchesByEquipe1(@PathVariable int id) {
        return matchService.getMatchByEquipe1Id(id);
    }
    @GetMapping("/equipe2/{id}")
    public List<Match> getMatchesByEquipe2(@PathVariable int id) {
        return matchService.getMatchByEquipe2Id(id);
    }
    @GetMapping("/matchesbyide1")
    public List<Match> getMatchesByide1(@RequestParam int id){
        return matchService.getMatchByEquipe1Id(id);
    }
    @PostMapping
    public boolean createMatch(@RequestBody Match match) {
        return matchService.addMatch(match);
    }
    @PutMapping("/{id}")
    public boolean updateMatch(@PathVariable int id,@RequestBody Match match) {
        return matchService.updateMatch(id,match);
    }
    @DeleteMapping("/{id}")
    public boolean deleteMatch(@PathVariable int id) {
        return matchService.deleteMatch(id);
    }
}
