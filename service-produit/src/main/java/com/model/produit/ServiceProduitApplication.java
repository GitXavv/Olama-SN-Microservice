package com.model.produit;

import com.model.produit.dao.ProduitRepository;
import com.model.produit.model.Produit;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ServiceProduitApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceProduitApplication.class, args);
    }

    @Bean
    ApplicationRunner start(ProduitRepository repository) {
        return args -> {
            repository.save(new Produit("Ordinateur LENOVO", 418000, 10));
            repository.save(new Produit("Souris Logitech", 15000, 50));
            repository.save(new Produit("Samsung Galaxy S23", 380000 , 25));
        };
    }
}
