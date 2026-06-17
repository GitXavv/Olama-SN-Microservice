package com.model.utilisateur;

import com.model.utilisateur.dao.UtilisateurRepository;
import com.model.utilisateur.model.Utilisateur;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ServiceUtilisateurApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceUtilisateurApplication.class, args);
    }

    @Bean
    ApplicationRunner start(UtilisateurRepository repository) {
        return args -> {
            repository.save(new Utilisateur("Dupont", "alice@example.com"));
            repository.save(new Utilisateur("Martin", "bob@example.com"));
        };
    }
}
