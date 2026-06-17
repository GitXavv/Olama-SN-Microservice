package com.model.commande.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "commandes")
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime date;
    private Long productId;
    private int quantite;
    private String statut;

    protected Commande() {}

    public Commande(Long productId, int quantite, String statut) {
        this.date = LocalDateTime.now();
        this.productId = productId;
        this.quantite = quantite;
        this.statut = statut;
    }

    public Long getId() { return id; }
    public LocalDateTime getDate() { return date; }
    public Long getProductId() { return productId; }
    public int getQuantite() { return quantite; }
    public String getStatut() { return statut; }

    public void setId(Long id) { this.id = id; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public void setProductId(Long productId) { this.productId = productId; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public void setStatut(String statut) { this.statut = statut; }
}
