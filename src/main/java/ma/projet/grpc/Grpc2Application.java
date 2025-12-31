package ma.projet.grpc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale Spring Boot pour le service gRPC de gestion bancaire
 *
 * Cette application implémente un service gRPC complet pour la gestion des
 * comptes bancaires.
 * Elle utilise Spring Boot 3.x avec Spring Data JPA et gRPC pour fournir une
 * API
 * performante et typée pour les opérations bancaires.
 *
 * Fonctionnalités principales :
 * - Service gRPC pour les opérations CRUD sur les comptes
 * - Base de données H2 en mémoire pour le développement
 * - Génération automatique du schéma de base de données
 * - Logging détaillé pour le débogage
 * - Console H2 accessible pour l'inspection des données
 *
 * Le service gRPC écoute sur le port 9090 et fournit les opérations suivantes :
 * - Récupération de tous les comptes
 * - Recherche de compte par ID
 * - Calcul des statistiques de solde
 * - Création de nouveaux comptes
 *
 * Technologies utilisées :
 * - Spring Boot 3.2.0
 * - gRPC 1.53.0 avec Protobuf 3.22.0
 * - Spring Data JPA avec Hibernate
 * - Base de données H2
 * - Lombok pour réduire le code boilerplate
 *
 * @author Halmaoui Abdellah
 * @version 1.0
 * @since 2025
 */
@SpringBootApplication
public class Grpc2Application {

    /**
     * Point d'entrée principal de l'application
     *
     * @param args Arguments de ligne de commande (non utilisés dans cette
     *             application)
     */
    public static void main(String[] args) {
        SpringApplication.run(Grpc2Application.class, args);
    }
}
