package oussama.microservices.messaging.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

import java.io.Serializable;

/**
 * Classe représentant un utilisateur
 * Entité sérialisable pour le transfert via RabbitMQ
 * @author Zineb
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class User implements Serializable {
    /** Identifiant unique de l'utilisateur */
    private String userId;
    /** Nom de l'utilisateur */
    private String userName;
}
