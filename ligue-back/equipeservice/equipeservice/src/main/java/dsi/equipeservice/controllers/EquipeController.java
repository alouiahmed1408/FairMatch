package dsi.equipeservice.controllers;


import dsi.equipeservice.Services.EquipeService;
import dsi.equipeservice.entities.Equipe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api2/equipes")
public class EquipeController {
    @Autowired
    EquipeService equipeService;
    @GetMapping
    public List<Equipe> getAllEquipes(){
        return equipeService.findAll();
    }
    @GetMapping("/{id}")
    public Equipe getEquipe(@PathVariable int id){
        return equipeService.findById(id);
    }
    @GetMapping("/search/by-name")
    public List<Equipe> getEquipesByName(@RequestParam String name){
        return equipeService.findByName(name);
    }

    @GetMapping("/search/by-ville")
    public List<Equipe> getEquipesByVille(@RequestParam String ville){
        return equipeService.findByVille(ville);
    }

    @GetMapping("/search/by-ligue")
    public List<Equipe> getEquipesByIdLigue(@RequestParam int idLigue){
        return equipeService.findByIdLigue(idLigue);
    }
    @PostMapping
    public boolean addEquipe(@RequestBody Equipe equipe) {
        return equipeService.add(equipe);
    }
    @PutMapping("/{id}")
    public Equipe updateEquipe(@PathVariable int id, @RequestBody Equipe equipe) {
        return equipeService.updateEquipe(id, equipe);
    }
    @DeleteMapping("/{id}")
    public boolean deleteEquipe(@PathVariable int id) {
        return equipeService.deleteEquipe(id);
    }

}
