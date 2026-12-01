package dsi.equipeservice.Services;

import dsi.equipeservice.entities.Equipe;

import java.util.List;

public interface IEquipeService {
    public List<Equipe> findAll();
    public List<Equipe> findByName(String name);
    public List<Equipe> findByVille(String ville);
    public Equipe findById(int id);
    public List<Equipe> findByIdLigue(int idLigue);
    public boolean add(Equipe equipe);
    public Equipe updateEquipe(int code,Equipe equipe);
    public boolean deleteEquipe(int code);
}
