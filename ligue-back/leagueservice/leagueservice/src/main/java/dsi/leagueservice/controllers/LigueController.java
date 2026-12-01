package dsi.leagueservice.controllers;


import dsi.leagueservice.Services.LigueService;
import dsi.leagueservice.entities.Ligue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api1/ligues")
public class LigueController {
    @Autowired
    LigueService ligueService;

    @GetMapping
    public List<Ligue> getAllLigues() {
        return ligueService.selectAll();
    }
    @GetMapping("/{id}")
    public Ligue getLigueById(@PathVariable int id) {
        return ligueService.findById(id);
    }
    @GetMapping("/nom/{nom}")
    public List<Ligue> getLiguesByNom(@PathVariable String nom) {
        return ligueService.findAllByNom(nom);
    }
    @GetMapping("/saison/{saison}")
    public List<Ligue> getLiguesBySaison(@PathVariable String saison) {
        return ligueService.findAllBySaison(saison);
    }
    @PostMapping
    public boolean createLigue(@RequestBody Ligue ligue) {
        return ligueService.addLigue(ligue);
    }
    @PutMapping("/{id}")
    public Ligue updateLigue(@PathVariable int id,
                             @RequestBody Ligue ligue) {

        return ligueService.updateLigue(id, ligue);
    }
    @DeleteMapping("/{id}")
    public boolean deleteLigue(@PathVariable int id) {
        return ligueService.deleteLigue(id);
    }
}
