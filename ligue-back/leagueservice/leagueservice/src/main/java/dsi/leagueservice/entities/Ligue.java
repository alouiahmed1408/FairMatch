package dsi.leagueservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Ligue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String saison;

    public Ligue() {
    }

    public Ligue(String name, String saison) {
        this.name = name;
        this.saison = saison;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSaison() {
        return saison;
    }

    public void setSaison(String saison) {
        this.saison = saison;
    }

    @Override
    public String toString() {
        return "Ligue{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", saison=" + saison +
                '}';
    }
}
