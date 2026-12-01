package dsi.joueurmanagement.controllers;

import dsi.joueurmanagement.Services.JoueurService;
import dsi.joueurmanagement.entities.Joueur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api3/joueurs")
@CrossOrigin(origins = "*")
public class JoueurController {
    @Autowired
    private JoueurService joueurService;
    @GetMapping
    public List<Joueur> getJoueurs() {
        return joueurService.findAll();
    }
    @GetMapping("/par-equipe")
    public List<Joueur> getJoueursByEquipeId(@RequestParam int equipeId) {
        return joueurService.findByEquipeId(equipeId);
    }
    @GetMapping("/recherche")
    public List<Joueur> getJoueursByNomPrenom(
            @RequestParam String nom,
            @RequestParam String prenom) {

        return joueurService.findByNomJoueurAndPrenomJoueur(nom, prenom);
    }
    @GetMapping("/{id}")
    public Joueur getJoueurById(@PathVariable int id) {
        return joueurService.findByIdJoueur(id);
    }
    @PostMapping
    public boolean createJoueur(@RequestBody Joueur joueur) {
        return joueurService.addJoueur(joueur);
    }
    @PutMapping("/{id}")
    public Joueur updateJoueur(@RequestBody Joueur joueur, @PathVariable int id) {
        return joueurService.updateJoueur(id,joueur);
    }
    @PutMapping("/{id}/cartons-jaunes/{nbcj}")
    public boolean updateCJJoueur(@PathVariable int id,
                                  @PathVariable int nbcj) {
        return joueurService.updateCartonsJaunes(id, nbcj);
    }
    @PutMapping("/{id}/cartons-rouges/{nbrj}")
    public boolean updateRougesJoueur(@PathVariable int id,
                                      @PathVariable int nbrj) {
        return joueurService.updateCartonsRouges(id, nbrj);
    }
    @DeleteMapping("/{id}")
    public boolean deleteJoueur(@PathVariable int id) {
        return joueurService.deleteJoueur(id);
    }


}
