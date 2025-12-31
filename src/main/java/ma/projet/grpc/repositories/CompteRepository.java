package ma.projet.grpc.repositories;

import ma.projet.grpc.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository Spring Data JPA pour l'entité Compte
 *
 * Cette interface étend JpaRepository pour bénéficier automatiquement des
 * méthodes
 * CRUD de base sans implémentation manuelle. Elle fournit une abstraction
 * de la couche d'accès aux données pour les comptes bancaires.
 *
 * Méthodes héritées automatiquement :
 * - findAll() : Récupère tous les comptes
 * - findById(String id) : Recherche un compte par son identifiant
 * - save(Compte compte) : Sauvegarde ou met à jour un compte
 * - deleteById(String id) : Supprime un compte par son identifiant
 * - count() : Compte le nombre total de comptes
 * - existsById(String id) : Vérifie l'existence d'un compte
 *
 * Le repository utilise l'identifiant de type String (UUID) pour les comptes.
 * Spring Data JPA génère automatiquement l'implémentation à l'exécution
 * en se basant sur les conventions de nommage des méthodes.
 *
 * @author Halmaoui Abdellah
 * @version 1.0
 * @since 2025
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, String> {
    // Les méthodes CRUD de base sont héritées de JpaRepository
    // findAll(), findById(), save(), delete(), etc.

    // Possibilité d'ajouter des méthodes personnalisées ici si nécessaire
    // Exemple: List<Compte> findByType(String type);
    // Exemple: List<Compte> findBySoldeGreaterThan(float solde);
}
