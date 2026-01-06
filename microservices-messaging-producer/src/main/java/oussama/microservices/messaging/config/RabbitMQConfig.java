package oussama.microservices.messaging.config;

import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuration RabbitMQ pour le Producer
 * Configure la connexion et les beans nécessaires pour RabbitMQ
 * @author Zineb
 * @version 1.0
 */
@Configuration
public class RabbitMQConfig {

    /** Hôte du serveur RabbitMQ */
    @Value("${spring.rabbitmq.host}")
    String host;

    /** Nom d'utilisateur RabbitMQ */
    @Value("${spring.rabbitmq.username}")
    String username;

    /** Mot de passe RabbitMQ */
    @Value("${spring.rabbitmq.password}")
    String password;

    /** Port du serveur RabbitMQ */
    @Value("${spring.rabbitmq.port}")
    int port;

    /**
     * Crée la factory de connexion RabbitMQ avec mise en cache
     * @return La factory de connexion configurée
     */
    @Bean
    CachingConnectionFactory connectionFactory() {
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
