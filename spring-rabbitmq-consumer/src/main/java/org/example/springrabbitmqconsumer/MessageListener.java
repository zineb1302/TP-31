package org.example.springrabbitmqconsumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Classe d'écoute des messages RabbitMQ
 * Réceptionne et traite les messages de la file d'attente
 * @author Zineb
 * @version 1.0
 */
@Component
public class MessageListener {

    /**
     * Méthode d'écoute qui reçoit les messages de la queue RabbitMQ
     * Affiche le message reçu dans la console
     * @param message Le message personnalisé reçu de la queue
     */
    @RabbitListener(queues = MQConfig.QUEUE)
    public void listener(CustomMessage message) {
        System.out.println(message);
    }
}
