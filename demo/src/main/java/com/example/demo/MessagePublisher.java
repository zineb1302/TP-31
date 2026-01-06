package com.example.demo;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.UUID;

/**
 * Contrôleur REST pour la publication de messages
 * Expose un endpoint pour envoyer des messages vers RabbitMQ
 * @author Zineb
 * @version 1.0
 */
@RestController
public class MessagePublisher {

    /** Template RabbitMQ pour l'envoi de messages */
    @Autowired
    private RabbitTemplate template;

    /**
     * Endpoint pour publier un message vers la queue RabbitMQ
     * Génère un ID unique et ajoute la date actuelle au message
     * @param message Le message personnalisé à publier
     * @return Confirmation de publication du message
     */
    @PostMapping("/publish")
    public String publishMessage(@RequestBody CustomMessage message) {
        // Génération d'un identifiant unique pour le message
        message.setMessageId(UUID.randomUUID().toString());
        // Attribution de la date actuelle
        message.setMessageDate(new Date());

        // Envoi du message vers l'exchange RabbitMQ
        template.convertAndSend(MQConfig.EXCHANGE, MQConfig.ROUTING_KEY, message);
        return "Message Published";
    }
}
