package oussama.microservices.messaging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Producer RabbitMQ
 * Point d'entrée pour le microservice de production de messages
 * @author Zineb
 * @version 1.0
 */
@SpringBootApplication
public class MessagingApplication {
    /**
     * Méthode principale qui démarre l'application Spring Boot
     * @param args Arguments de la ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(MessagingApplication.class, args);
    }
}
