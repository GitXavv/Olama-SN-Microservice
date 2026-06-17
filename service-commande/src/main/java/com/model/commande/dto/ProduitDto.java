package com.model.commande.dto;

public class ProduitDto {

    private Long id;
    private String nom;
    private double prix;
    private int quantiteStock;

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public double getPrix() { return prix; }
    public int getQuantiteStock() { return quantiteStock; }

    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setQuantiteStock(int quantiteStock) { this.quantiteStock = quantiteStock; }
}
