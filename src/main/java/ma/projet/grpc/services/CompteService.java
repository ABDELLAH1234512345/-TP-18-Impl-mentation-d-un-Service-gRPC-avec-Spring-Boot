package ma.projet.grpc.services;

import ma.projet.grpc.entities.Compte;
import ma.projet.grpc.repositories.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des comptes bancaires
 *
 * Cette classe implémente la logique métier pour les opérations sur les
 * comptes.
 * Elle fait office de couche intermédiaire entre les contrôleurs gRPC et
 * la couche d'accès aux données (repository). Elle encapsule les règles
 * métier et les traitements complexes.
 *
 * Le service utilise l'injection de dépendances Spring pour obtenir
 * une instance du repository CompteRepository. Toutes les méthodes
 * sont documentées et gèrent les cas d'erreur appropriés.
 *
 * Fonctionnalités :
 * - Récupération de tous les comptes
 * - Recherche de compte par identifiant
 * - Sauvegarde de nouveaux comptes ou mise à jour existants
 * - Suppression de comptes
 * - Comptage du nombre total de comptes
 *
 * @author Halmaoui Abdellah
 * @version 1.0
 * @since 2025
 */
@Service
public class CompteService {

    /**
     * Repository pour l'accès aux données des comptes
     * Injecté automatiquement par Spring via le constructeur
     */
    private final CompteRepository compteRepository;

    /**
     * Constructeur avec injection de dépendances
     *
     * @param compteRepository Le repository des comptes injecté par Spring
     */
    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    /**
     * Récupère la liste complète de tous les comptes bancaires
     *
     * @return Liste de tous les comptes présents en base de données
     */
    public List<Compte> findAllComptes() {
        return compteRepository.findAll();
    }

    /**
     * Recherche un compte bancaire par son identifiant unique
     *
     * @param id L'identifiant unique du compte à rechercher
     * @return Le compte trouvé ou null si aucun compte n'existe avec cet ID
     */
    public Compte findCompteById(String id) {
        return compteRepository.findById(id).orElse(null);
    }

    /**
     * Sauvegarde un compte bancaire (création ou mise à jour)
     *
     * Si l'identifiant du compte est null, un nouveau compte sera créé
     * avec un identifiant généré automatiquement. Sinon, le compte existant
     * sera mis à jour.
     *
     * @param compte Le compte à sauvegarder
     * @return Le compte sauvegardé avec son identifiant généré
     */
    public Compte saveCompte(Compte compte) {
        return compteRepository.save(compte);
    }

    /**
     * Supprime un compte bancaire par son identifiant
     *
     * @param id L'identifiant du compte à supprimer
     * @throws IllegalArgumentException si l'identifiant est null
     */
    public void deleteCompte(String id) {
        compteRepository.deleteById(id);
    }

    /**
     * Compte le nombre total de comptes bancaires en base
     *
     * @return Le nombre total de comptes
     */
    public long countComptes() {
        return compteRepository.count();
    }
}
