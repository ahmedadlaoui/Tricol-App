package com.tricol.DAO;


import com.tricol.model.Fournisseur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class FournisseurDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public boolean insertFournisseur(Fournisseur fournisseur) {
        try {
            entityManager.persist(fournisseur);
            return true;
        } catch (Exception e) {
            System.out.println("Error Inserting record in database :" + e.getMessage());
            return false;
        }
    }

    @Transactional
    public boolean updateFournisseur(Fournisseur fournisseur) {
        try {
            Fournisseur managed = entityManager.merge(fournisseur);
            System.out.println(managed);
            return true;
        } catch (Exception e) {
            System.out.println("Error Updating record in database : " + e.getMessage());
            return false;
        }
    }

    @Transactional
    public boolean deleteFournisseur(long id) {
        try {
            Fournisseur fournisseurToRemove = getFournisseur(id);
            if (fournisseurToRemove == null) {
                System.out.println("No record found with id " + id);
                return false;
            }
            entityManager.remove(fournisseurToRemove);
            return true;
        } catch (Exception e) {
            System.out.println("Error Deleting record from database : " + e.getMessage());
            return false;
        }
    }

    @Transactional(readOnly = true)
    public Fournisseur getFournisseur(long id) {
        try {
            return entityManager.find(Fournisseur.class, id);
        } catch (Exception e) {
            System.out.println("Error Getting record from database : " + e.getMessage());
            return null;
        }
    }
}
