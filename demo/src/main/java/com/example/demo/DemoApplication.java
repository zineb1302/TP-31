package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Demo RabbitMQ
 * Point d'entrée de l'application de démonstration
 * @author Zineb
 * @version 1.0
 */
@SpringBootApplication
public class DemoApplication {

    /**
     * Méthode principale qui démarre l'application Spring Boot
     * @param args Arguments de la ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

}
