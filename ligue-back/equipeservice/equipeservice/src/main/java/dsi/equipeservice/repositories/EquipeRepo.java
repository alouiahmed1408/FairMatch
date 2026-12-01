package dsi.equipeservice.repositories;

import dsi.equipeservice.entities.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipeRepo extends JpaRepository<Equipe,Integer> {
    public List<Equipe> findByVille(String ville);
    public List<Equipe> findByNom(String name);
    public Equipe findById(int id);
    public List<Equipe> findByIdLigue(int idLigue);
}
