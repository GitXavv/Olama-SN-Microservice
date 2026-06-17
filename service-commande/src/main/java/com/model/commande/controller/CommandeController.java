package com.model.commande.controller;

import com.model.commande.client.ProduitClient;
import com.model.commande.dao.CommandeRepository;
import com.model.commande.dto.ProduitDto;
import com.model.commande.model.Commande;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/commandes")
public class CommandeController {

    @Autowired
    private CommandeRepository repository;

    @Autowired
    private ProduitClient produitClient;

    @PostMapping
    public ResponseEntity<?> creerCommande(@RequestBody Commande commande) {
        ProduitDto produit = produitClient.getProductById(commande.getProductId());
        if (produit.getQuantiteStock() < commande.getQuantite()) {
            return ResponseEntity.badRequest().body("Stock insuffisant pour le produit " + commande.getProductId());
        }
        commande.setDate(LocalDateTime.now());
        Commande sauvegardee = repository.save(commande);

        produit.setQuantiteStock(produit.getQuantiteStock() - commande.getQuantite());
        produitClient.updateProduct(commande.getProductId(), produit);

        return ResponseEntity.ok(sauvegardee);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Commande> trouverCommande(@PathVariable Long id) {
        return repository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}
