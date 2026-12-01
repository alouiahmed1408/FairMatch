package dsi.sanctionmanagement.controllers;


import dsi.sanctionmanagement.Services.SanctionService;
import dsi.sanctionmanagement.entities.Sanction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api5/sanctions")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class SanctionController {
    @Autowired
    private SanctionService sanctionService;
    @GetMapping
    public List<Sanction> getAllSanctions() {
        return sanctionService.findAllSanctions();
    }
    @GetMapping("/{id}")
    public Sanction getSanctionById(@PathVariable int id) {
        return sanctionService.findById(id);
    }
    @GetMapping("/joueur/{id}")
    public List<Sanction> getSanctionsByJoueur(@PathVariable int id) {
        return sanctionService.findByJoueur(id);
    }
    @GetMapping("/match/{id}")
    public List<Sanction> getSanctionsByMatch(@PathVariable int id) {
        return sanctionService.findByMatche(id);
    }
    @PostMapping
    public boolean createSanction(@RequestBody Sanction sanction) {
        return sanctionService.addSanction(sanction);
    }
    @PutMapping("/{id}")
    public boolean updateSanction(@PathVariable int id,
                                  @RequestBody Sanction sanction) {
        return sanctionService.updateSanction(id,sanction);
    }
    @DeleteMapping("/{id}")
    public boolean deleteSanction(@PathVariable int id) {
        return sanctionService.deleteSanction(id);
    }
}
