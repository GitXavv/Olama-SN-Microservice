package com.model.commande.client;

import com.model.commande.dto.ProduitDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "service-produit")
public interface ProduitClient {

    @GetMapping("/produits/{id}")
    ProduitDto getProductById(@PathVariable Long id);

    @PutMapping("/produits/{id}")
    ProduitDto updateProduct(@PathVariable Long id, @RequestBody ProduitDto produitDto);
}
