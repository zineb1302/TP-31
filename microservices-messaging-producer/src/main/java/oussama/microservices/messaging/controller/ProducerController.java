package oussama.microservices.messaging.controller;

import oussama.microservices.messaging.domain.User;
import oussama.microservices.messaging.service.ProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la production de messages
 * Expose les endpoints pour envoyer des messages vers RabbitMQ
 * @author Zineb
 * @version 1.0
 */
@RestController
@RequestMapping("/api/")
public class ProducerController {

    /** Service de production de messages */
    private final ProducerService producerService;
    /** Logger pour le suivi des opérations */
    private static final Logger logger = LoggerFactory.getLogger(ProducerController.class);

    /**
     * Constructeur avec injection du service Producer
     * @param producerService Le service de production de messages
     */
    @Autowired
    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }

    /**
     * Endpoint pour envoyer un utilisateur vers la queue RabbitMQ
     * @param user L'utilisateur à envoyer
     * @return Réponse HTTP avec confirmation d'envoi
     */
    @PostMapping("/produce")
    public ResponseEntity<String> sendMessage(@RequestBody User user) {
        producerService.sendMessage(user);
        logger.info("user sent: " + user);
        return ResponseEntity.ok("user sent: " + user);
    }
}
