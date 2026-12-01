package dsi.joueurmanagement.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Joueur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idJoueur;
    private String nomJoueur;
    private String prenomJoueur;
    private int nbCartonsJaunnes;
    private int nbCartonsRouges;
    private boolean suspendu;
    private int equipeId;

    public Joueur(String nomJoueur, String prenomJoueur, int nbCartonsJaunnes, int nbCartonsRouges, boolean suspendu, int equipeId) {
        this.nomJoueur = nomJoueur;
        this.prenomJoueur = prenomJoueur;
        this.nbCartonsJaunnes = nbCartonsJaunnes;
        this.nbCartonsRouges = nbCartonsRouges;
        this.suspendu = suspendu;
        this.equipeId = equipeId;
    }

    public Joueur() {
    }

    public int getIdJoueur() {
        return idJoueur;
    }


    public String getNomJoueur() {
        return nomJoueur;
    }

    public void setNomJoueur(String nomJoueur) {
        this.nomJoueur = nomJoueur;
    }

    public String getPrenomJoueur() {
        return prenomJoueur;
    }

    public void setPrenomJoueur(String prenomJoueur) {
        this.prenomJoueur = prenomJoueur;
    }

    public int getNbCartonsJaunnes() {
        return nbCartonsJaunnes;
    }

    public void setNbCartonsJaunnes(int nbCartonsJaunnes) {
        this.nbCartonsJaunnes = nbCartonsJaunnes;
    }

    public int getNbCartonsRouges() {
        return nbCartonsRouges;
    }

    public void setNbCartonsRouges(int nbCartonsRouges) {
        this.nbCartonsRouges = nbCartonsRouges;
    }

    public boolean isSuspendu() {
        return suspendu;
    }

    public void setSuspendu(boolean suspendu) {
        this.suspendu = suspendu;
    }

    public int getEquipeId() {
        return equipeId;
    }

    public void setEquipeId(int equipeId) {
        this.equipeId = equipeId;
    }

    @Override
    public String toString() {
        return "Joueur{" +
                "idJoueur=" + idJoueur +
                ", nomJoueur='" + nomJoueur + '\'' +
                ", prenomJoueur='" + prenomJoueur + '\'' +
                ", nbCartonsJaunnes=" + nbCartonsJaunnes +
                ", nbCartonsRouges=" + nbCartonsRouges +
                ", suspendu=" + suspendu +
                ", equipeId=" + equipeId +
                '}';
    }
}
