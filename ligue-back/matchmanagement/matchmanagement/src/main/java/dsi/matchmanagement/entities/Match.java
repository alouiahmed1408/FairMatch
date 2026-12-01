package dsi.matchmanagement.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMatch;
    private LocalDateTime date;
    private String score;
    private int equipe1Id;
    private int equipe2Id;

    public Match(LocalDateTime date, String score, int equipe1Id, int equipe2Id) {
        this.date = date;
        this.score = score;
        this.equipe1Id = equipe1Id;
        this.equipe2Id = equipe2Id;
    }

    public Match() {
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public int getEquipe1Id() {
        return equipe1Id;
    }

    public void setEquipe1Id(int equipe1Id) {
        this.equipe1Id = equipe1Id;
    }

    public int getEquipe2Id() {
        return equipe2Id;
    }

    public void setEquipe2Id(int equipe2Id) {
        this.equipe2Id = equipe2Id;
    }

    public int getIdMatch() {
        return idMatch;
    }

    @Override
    public String toString() {
        return "Match{" +
                "idMatch=" + idMatch +
                ", date=" + date +
                ", score='" + score + '\'' +
                ", equipe1Id=" + equipe1Id +
                ", equipe2Id=" + equipe2Id +
                '}';
    }
}
