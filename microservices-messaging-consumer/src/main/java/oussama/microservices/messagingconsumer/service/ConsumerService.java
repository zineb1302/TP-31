package oussama.microservices.messagingconsumer.service;

import oussama.microservices.messagingconsumer.domain.User;
import oussama.microservices.messagingconsumer.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service de consommation de messages RabbitMQ
 * Réceptionne les messages et persiste les utilisateurs en base de données
 * @author Zineb
 * @version 1.0
 */
@Service
public class ConsumerService {

    /** Repository pour la persistance des utilisateurs */
    private final UserRepository userRepository;
    /** Logger pour le suivi des opérations */
    private static final Logger logger = LoggerFactory.getLogger(ConsumerService.class);

    /**
     * Constructeur avec injection du repository
     * @param userRepository Le repository pour les opérations sur les utilisateurs
     */
    @Autowired
    public ConsumerService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Méthode d'écoute qui reçoit les utilisateurs de la queue RabbitMQ
     * Persiste l'utilisateur reçu en base de données
     * @param user L'utilisateur reçu de la queue
     */
    @RabbitListener(queues = "${spring.rabbitmq.queue}")
    public void receivedMessage(User user) {
        // Sauvegarde de l'utilisateur en base de données
        User saved = userRepository.save(user);
        logger.info("persisted " + saved);
        logger.info("User recieved: " + user);
    }
}
