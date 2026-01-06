package oussama.microservices.messaging.service;

import oussama.microservices.messaging.domain.User;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Service de production de messages RabbitMQ
 * Gère l'envoi des messages vers la queue RabbitMQ
 * @author Zineb
 * @version 1.0
 */
@Service
public class ProducerService {

    /** Template RabbitMQ pour l'envoi de messages */
    private final RabbitTemplate rabbitTemplate;

    /** Nom de l'exchange configuré */
    @Value("${spring.rabbitmq.exchange}")
    private String exchange;

    /** Clé de routage configurée */
    @Value("${spring.rabbitmq.routingkey}")
    private String routingkey;

    /**
     * Constructeur avec injection du template RabbitMQ
     * @param rabbitTemplate Le template pour les opérations RabbitMQ
     */
    @Autowired
    public ProducerService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Envoie un utilisateur vers la queue RabbitMQ
     * @param user L'utilisateur à envoyer
     */
    public void sendMessage(User user) {
        rabbitTemplate.convertAndSend(exchange, routingkey, user);
    }
}
