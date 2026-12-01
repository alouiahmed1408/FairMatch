package dsi.sanctionmanagement.repositories;

import dsi.sanctionmanagement.entities.Sanction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SanctionRepo extends JpaRepository<Sanction,Integer> {
    public List<Sanction> findByIdJoueur(int iDjoueur);
    public List<Sanction> findByIdMatche(int matche);
    public Sanction findById(int idSanction);

}
