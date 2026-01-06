package oussama.microservices.messagingconsumer.repository;

import oussama.microservices.messagingconsumer.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository pour la gestion des utilisateurs
 * Fournit les opérations CRUD sur l'entité User via JPA
 * @author Zineb
 * @version 1.0
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Hérite des méthodes CRUD de JpaRepository
}
