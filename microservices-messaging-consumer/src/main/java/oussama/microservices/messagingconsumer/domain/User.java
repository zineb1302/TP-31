package oussama.microservices.messagingconsumer.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 * Entité JPA représentant un utilisateur
 * Mappée sur la table 'user' en base de données
 * @author Zineb
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "user")
public class User implements Serializable {

    /** Identifiant auto-généré en base de données */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Identifiant métier de l'utilisateur */
    private String userId;
    /** Nom de l'utilisateur */
    private String userName;
}
