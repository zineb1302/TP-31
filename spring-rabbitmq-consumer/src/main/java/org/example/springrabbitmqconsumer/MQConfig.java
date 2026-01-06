package org.example.springrabbitmqconsumer;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuration RabbitMQ pour le Consumer
 * Définit les beans nécessaires pour la connexion et la gestion des messages
 * @author Zineb
 * @version 1.0
 */
@Configuration
public class MQConfig {
    // Nom de la file d'attente pour les messages
    // Nom de l'exchange pour le routage des messages
    // Clé de routage pour diriger les messages
    public static final String QUEUE = "2ite_micro_message_queue";
    public static final String EXCHANGE = "2ite_micro_message_exchange";
    public static final String ROUTING_KEY = "message_routingKey";

    /**
     * Crée et configure la file d'attente RabbitMQ
     * @return La file d'attente configurée
     */
    @Bean
    public Queue queue() {
        return new Queue(QUEUE);
    }

    /**
     * Crée l'exchange de type Topic pour le routage des messages
     * @return L'exchange Topic configuré
     */
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE);
    }

    /**
     * Crée le binding entre la queue et l'exchange avec la clé de routage
     * @param queue La file d'attente à lier
     * @param exchange L'exchange auquel lier la queue
     * @return Le binding configuré
     */
    @Bean
    public Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with(ROUTING_KEY);
    }

    /**
     * Configure le convertisseur de messages JSON
     * @return Le convertisseur Jackson pour les messages JSON
     */
    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Configure le template RabbitMQ avec le convertisseur de messages
     * @param connectionFactory La factory de connexion RabbitMQ
     * @return Le template AMQP configuré
     */
    @Bean
    public AmqpTemplate template(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter());
        return template;
    }
}