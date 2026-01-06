package org.example.springrabbitmqconsumer;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

/**
 * Classe représentant un message personnalisé
 * Contient les informations d'un message échangé via RabbitMQ
 * @author Zineb
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CustomMessage {
    /** Identifiant unique du message */
    private String messageId;
    /** Contenu du message */
    private String message;
    /** Date de création du message */
    private Date messageDate;
}
