# TP-31 : Microservices Spring Boot avec RabbitMQ

## 📋 Description
Ce projet implémente une architecture microservices utilisant **RabbitMQ** pour la messagerie asynchrone avec persistance MySQL.

**Auteur** : Zineb  
**Date** : 2025

---

## 🛠️ Technologies utilisées
- **Spring Boot 3.x** - Framework backend Java
- **RabbitMQ** - Message broker AMQP
- **MySQL** - Base de données relationnelle
- **Spring AMQP** - Intégration RabbitMQ
- **Maven** - Gestion des dépendances

---

## 📁 Structure du projet
```
TP-31-Zineb/
├── demo/                              # Application de démonstration
│   ├── src/main/java/
│   │   ├── DemoApplication.java
│   │   ├── RabbitConfig.java
│   │   ├── MessageListener.java
│   │   └── Message.java
│   └── pom.xml
├── microservices-messaging-producer/  # Service producteur
│   ├── src/main/java/
│   │   ├── ProducerApplication.java
│   │   ├── MessageProducer.java
│   │   └── RabbitMQConfig.java
│   └── pom.xml
├── microservices-messaging-consumer/  # Service consommateur
│   ├── src/main/java/
│   │   ├── ConsumerApplication.java
│   │   ├── MessageConsumer.java
│   │   └── MessageRepository.java
│   └── pom.xml
└── spring-rabbitmq-consumer/          # Consumer RabbitMQ
    └── pom.xml
```

---

## 🚀 Installation et exécution

### Prérequis
- Java 17+
- Maven 3.8+
- RabbitMQ Server
- MySQL Server

### Démarrer RabbitMQ
```bash
# Avec Docker
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management

# Interface: http://localhost:15672 (guest/guest)
```

### Démarrer MySQL
```bash
docker run -d --name mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=messages mysql:8
```

### Lancer les services
```bash
# Producer
cd microservices-messaging-producer
mvn spring-boot:run

# Consumer
cd microservices-messaging-consumer
mvn spring-boot:run
```

---

## 🔄 Architecture de messagerie

```
┌─────────────┐     ┌──────────────┐     ┌─────────────┐
│  Producer   │────▶│   RabbitMQ   │────▶│  Consumer   │
│  Service    │     │   Exchange   │     │   Service   │
└─────────────┘     └──────────────┘     └─────────────┘
                           │                    │
                           │                    ▼
                           │              ┌──────────┐
                           │              │  MySQL   │
                           └──────────────│ Database │
                                          └──────────┘
```

---

## 📌 Fonctionnalités
- ✅ Messagerie asynchrone avec RabbitMQ
- ✅ Format JSON pour les messages
- ✅ Persistance MySQL
- ✅ Architecture microservices
- ✅ Configuration externalisée

---

## 🔗 Configuration RabbitMQ

```yaml
spring:
  rabbitmq:
    host: localhost
    port: 5672
    username: guest
    password: guest
```

---

## 📚 Références
- [RabbitMQ Documentation](https://www.rabbitmq.com/documentation.html)
- [Spring AMQP](https://spring.io/projects/spring-amqp)
- [Spring Boot](https://spring.io/projects/spring-boot)

---
*Réalisé par Zineb - 2025*
