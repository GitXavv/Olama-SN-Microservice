package com.model.commande;

import com.model.commande.dao.CommandeRepository;
import com.model.commande.model.Commande;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class ServiceCommandeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceCommandeApplication.class, args);
    }

    @Bean
    ApplicationRunner start(CommandeRepository repository) {
        return args -> {
            repository.save(new Commande(1L, 3, "VALIDEE"));
            repository.save(new Commande(2L, 1, "EN_ATTENTE"));
            repository.save(new Commande(3L, 2, "EXPEDIEE"));
        };
    }
}
