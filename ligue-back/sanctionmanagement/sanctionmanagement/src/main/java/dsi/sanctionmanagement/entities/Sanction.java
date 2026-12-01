package dsi.sanctionmanagement.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Sanction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idSanction;
    private String sanctionType;
    private String sanctionDescription;
    private LocalDate sanctionDate;
    private String sanctionDuree;
    private int idJoueur;
    private int idMatche;

    public Sanction(String sanctionType, String sanctionDescription, LocalDate sanctionDate, String sanctionDuree, int idJoueur, int idMatche) {
        this.sanctionType = sanctionType;
        this.sanctionDescription = sanctionDescription;
        this.sanctionDate = sanctionDate;
        this.sanctionDuree = sanctionDuree;
        this.idJoueur = idJoueur;
        this.idMatche = idMatche;
    }

    public Sanction() {
    }

    public int getIdSanction() {
        return idSanction;
    }



    public String getSanctionType() {
        return sanctionType;
    }

    public void setSanctionType(String sanctionType) {
        this.sanctionType = sanctionType;
    }

    public String getSanctionDescription() {
        return sanctionDescription;
    }

    public void setSanctionDescription(String sanctionDescription) {
        this.sanctionDescription = sanctionDescription;
    }

    public LocalDate getSanctionDate() {
        return sanctionDate;
    }

    public void setSanctionDate(LocalDate sanctionDate) {
        this.sanctionDate = sanctionDate;
    }

    public String getSanctionDuree() {
        return sanctionDuree;
    }

    public void setSanctionDuree(String sanctionDuree) {
        this.sanctionDuree = sanctionDuree;
    }

    public int getIdJoueur() {
        return idJoueur;
    }

    public void setIdJoueur(int idJoueur) {
        this.idJoueur = idJoueur;
    }

    public int getIdMatche() {
        return idMatche;
    }

    public void setIdMatche(int idMatche) {
        this.idMatche = idMatche;
    }

    @Override
    public String toString() {
        return "Sanction{" +
                "idSanction=" + idSanction +
                ", sanctionType='" + sanctionType + '\'' +
                ", sanctionDescription='" + sanctionDescription + '\'' +
                ", sanctionDate=" + sanctionDate +
                ", sanctionDuree='" + sanctionDuree + '\'' +
                ", idJoueur=" + idJoueur +
                ", idMatche=" + idMatche +
                '}';
    }
}
