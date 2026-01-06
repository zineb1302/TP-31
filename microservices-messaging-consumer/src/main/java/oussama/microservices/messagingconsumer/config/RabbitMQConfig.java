package oussama.microservices.messagingconsumer.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuration RabbitMQ pour le Consumer
 * Configure la connexion, les queues et les exchanges RabbitMQ
 * @author Zineb
 * @version 1.0
 */
@Configuration
public class RabbitMQConfig {

    /** Nom de la file d'attente */
    @Value("${spring.rabbitmq.queue}")
    private String queue;

    /** Nom de l'exchange */
    @Value("${spring.rabbitmq.exchange}")
    private String exchange;

    /** Clé de routage */
    @Value("${spring.rabbitmq.routingkey}")
    private String routingKey;

    /** Nom d'utilisateur RabbitMQ */
    @Value("${spring.rabbitmq.username}")
    private String username;

    /** Mot de passe RabbitMQ */
    @Value("${spring.rabbitmq.password}")
    private String password;

    /** Hôte du serveur RabbitMQ */
    @Value("${spring.rabbitmq.host}")
    private String host;

    /** Port du serveur RabbitMQ */
    @Value("${spring.rabbitmq.port}")
    private int port;

    /**
     * Crée et configure la file d'attente durable
     * @return La file d'attente configurée
     */
    @Bean
    Queue queue() {
        return new Queue(queue, true);
    }

    /**
     * Crée l'exchange de type Direct pour le routage des messages
     * @return L'exchange Direct durable configuré
     */
    @Bean
    Exchange myExchange() {
        return ExchangeBuilder.directExchange(exchange).durable(true).build();
    }

    /**
     * Crée le binding entre la queue et l'exchange avec la clé de routage
     * @return Le binding configuré
     */
    @Bean
    Binding binding() {
        return BindingBuilder
                .bind(queue())
                .to(myExchange())
                .with(routingKey)
                .noargs();
    }

    /**
     * Crée la factory de connexion RabbitMQ avec mise en cache
     * @return La factory de connexion configurée
     */
    @Bean
    public ConnectionFactory connectionFactory() {
        CachingConnectionFactory cf = new CachingConnectionFactory(host, port);
        cf.setUsername(username);
        cf.setPassword(password);
        return cf;
    }

    /**
     * Configure le convertisseur de messages JSON
     * @return Le convertisseur Jackson pour la sérialisation JSON
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Configure le template RabbitMQ avec le convertisseur de messages
     * @param connectionFactory La factory de connexion à utiliser
     * @return Le template RabbitMQ configuré
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        final RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}
