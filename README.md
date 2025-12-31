# TP18 - Service gRPC de Gestion de Comptes Bancaires

## 📋 Description
Service gRPC haute performance pour la gestion des comptes bancaires avec Spring Boot. Implémente les opérations CRUD (Créer, Lire, Mettre à jour, Supprimer) sur les comptes via des appels RPC typés.

## 🛠️ Technologies Utilisées
- **Java 20** - Langage de programmation
- **Spring Boot 3.2.0** - Framework principal
- **gRPC 1.53.0** - Framework RPC haute performance
- **Protocol Buffers 3.22.0** - Format de sérialisation
- **Spring Data JPA** - Accès aux données
- **H2 Database** - Base de données en mémoire
- **Lombok** - Réduction du code boilerplate

## 🚀 Installation et Exécution

### Prérequis
- Java 20 ou supérieur
- Maven 3.6+

### Installation
```bash
# Cloner le projet
git clone <repository-url>
cd TP_18

# Compiler le projet (génère les classes gRPC depuis les .proto)
mvn clean compile

# Exécuter l'application
mvn spring-boot:run
```

Le service sera disponible sur le port **9090**.

## 📚 API gRPC

### Services Disponibles
- `getAllComptes()` - Récupère tous les comptes
- `getCompteById(GetCompteRequest)` - Récupère un compte par ID
- `saveCompte(SaveCompteRequest)` - Crée un nouveau compte
- `updateCompte(UpdateCompteRequest)` - Met à jour un compte existant
- `deleteCompte(DeleteCompteRequest)` - Supprime un compte

### Structure des Messages
```protobuf
// Compte (entité métier)
message Compte {
  string id = 1;
  double solde = 2;
  string dateCreation = 3;
  TypeCompte type = 4;
}

// Types de compte
enum TypeCompte {
  COURANT = 0;
  EPARGNE = 1;
}
```

## 🧪 Tests
```bash
# Exécuter les tests unitaires
mvn test

# Générer le rapport de couverture
mvn test jacoco:report
```

## 📁 Structure du Projet
```
TP_18/
├── src/
│   ├── main/
│   │   ├── java/ma/projet/grpc/
│   │   │   ├── Grpc2Application.java          # Classe principale
│   │   │   ├── entities/Compte.java           # Entité JPA
│   │   │   ├── repositories/CompteRepository.java # Interface repository
│   │   │   ├── services/CompteService.java   # Interface métier
│   │   │   └── controllers/CompteServiceImpl.java # Implémentation gRPC
│   │   ├── proto/CompteService.proto         # Définition Protobuf
│   │   └── resources/application.properties  # Configuration
│   └── test/                                 # Tests unitaires
├── pom.xml                                   # Configuration Maven
└── README.md                                 # Documentation
```

## 🔧 Configuration
Le service utilise une base de données H2 en mémoire. Configuration dans `application.properties` :
- Port gRPC : 9090
- Base de données : H2 (console accessible sur /h2-console)

## 👤 Auteur
**Halmaoui Abdellah** - Étudiant EMSI
- Email : halmaoui.abdellah@emsi.ma
- Organisation : École Marocaine des Sciences de l'Ingénieur (EMSI)
- GitHub : [ABDELLAH1234512345](https://github.com/ABDELLAH1234512345)

## 📝 Notes
- Le service gRPC offre de meilleures performances que REST pour les communications internes
- Utilise Protocol Buffers pour la sérialisation binaire efficace
- Compatible avec tous les langages supportant gRPC</content>