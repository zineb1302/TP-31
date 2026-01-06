package org.example.springrabbitmqconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Consumer RabbitMQ
 * Point d'entrée de l'application Spring Boot pour la consommation de messages
 * @author Zineb
 * @version 1.0
 */
@SpringBootApplication
public class SpringRabbitmqConsumerApplication {

    /**
     * Méthode principale qui démarre l'application Spring Boot
     * @param args Arguments de la ligne de commande
     */

    public static void main(String[] args) {
        SpringApplication.run(SpringRabbitmqConsumerApplication.class, args);
    }

}
