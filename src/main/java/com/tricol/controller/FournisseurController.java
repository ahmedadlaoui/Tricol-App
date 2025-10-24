package com.tricol.controller;

import com.tricol.DAO.FournisseurDAO;
import com.tricol.model.Fournisseur;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FournisseurController {

    private final FournisseurDAO fournisseurDAO;

    public FournisseurController(FournisseurDAO fournisseurDAO) {
        this.fournisseurDAO = fournisseurDAO;
    }

    // CREATE (Add fournisseur)
    @RequestMapping(value = "/Ajout", method = RequestMethod.POST)
    public ResponseEntity<?> addFournisseur(@RequestBody Fournisseur fournisseur) {
        try {
            if (fournisseurDAO.insertFournisseur(fournisseur)) {
                return ResponseEntity.status(HttpStatus.CREATED).body(fournisseur);
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error inserting fournisseur into database");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server error: " + e.getMessage());
        }
    }

    // READ (Get fournisseur by ID)
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<?> getFournisseurById(@PathVariable long id) {
        try {
            Fournisseur fournisseur = fournisseurDAO.getFournisseur(id);
            if (fournisseur == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Fournisseur not found with id: " + id);
            }
            return ResponseEntity.ok(fournisseur);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server error: " + e.getMessage());
        }
    }

    // UPDATE
    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    public ResponseEntity<?> updateFournisseur(@RequestBody Fournisseur fournisseur) {
        try {
            if (fournisseurDAO.updateFournisseur(fournisseur)) {
                return ResponseEntity.ok("Fournisseur updated successfully");
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error updating fournisseur");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server error: " + e.getMessage());
        }
    }

    // DELETE
    @RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<?> deleteFournisseur(@PathVariable long id) {
        try {
            if (fournisseurDAO.deleteFournisseur(id)) {
                return ResponseEntity.ok("Fournisseur deleted successfully");
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Fournisseur not found with id: " + id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server error: " + e.getMessage());
        }
    }
}
