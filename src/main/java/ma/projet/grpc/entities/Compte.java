package ma.projet.grpc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

/**
 * Entité JPA représentant un compte bancaire
 *
 * Cette classe définit la structure d'un compte bancaire dans la base de
 * données.
 * Elle utilise JPA (Java Persistence API) pour le mapping objet-relationnel
 * et gère automatiquement la génération des identifiants et les opérations
 * CRUD.
 *
 * Le compte bancaire contient les informations essentielles :
 * - Identifiant unique généré automatiquement (UUID)
 * - Solde actuel du compte
 * - Date de création du compte
 * - Type de compte (COURANT ou EPARGNE)
 *
 * L'entité est utilisée par le repository Spring Data JPA pour les opérations
 * de base de données et est convertie vers les messages Protobuf pour gRPC.
 *
 * @author Halmaoui Abdellah
 * @version 1.0
 * @since 2025
 */
@Entity
public class Compte {

    /**
     * Identifiant unique du compte bancaire
     * Généré automatiquement en utilisant la stratégie UUID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /**
     * Solde actuel du compte bancaire
     * Représenté en float pour les calculs financiers
     */
    private float solde;

    /**
     * Date de création du compte
     * Stockée sous forme de chaîne de caractères (format ISO recommandé)
     */
    private String dateCreation;

    /**
     * Type de compte bancaire
     * Valeurs possibles : "COURANT" ou "EPARGNE"
     */
    private String type; // COURANT ou EPARGNE

    /**
     * Constructeur par défaut requis par JPA
     */
    public Compte() {
    }

    /**
     * Constructeur avec paramètres pour créer un compte
     *
     * @param id           Identifiant du compte (optionnel, généré automatiquement
     *                     si null)
     * @param solde        Solde initial du compte
     * @param dateCreation Date de création du compte
     * @param type         Type de compte (COURANT ou EPARGNE)
     */
    public Compte(String id, float solde, String dateCreation, String type) {
        this.id = id;
        this.solde = solde;
        this.dateCreation = dateCreation;
        this.type = type;
    }

    // Getters et Setters avec documentation

    /**
     * Récupère l'identifiant unique du compte
     * 
     * @return L'identifiant du compte
     */
    public String getId() {
        return id;
    }

    /**
     * Définit l'identifiant du compte
     * 
     * @param id Le nouvel identifiant du compte
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Récupère le solde actuel du compte
     * 
     * @return Le solde du compte
     */
    public float getSolde() {
        return solde;
    }

    /**
     * Définit le solde du compte
     * 
     * @param solde Le nouveau solde du compte
     */
    public void setSolde(float solde) {
        this.solde = solde;
    }

    /**
     * Récupère la date de création du compte
     * 
     * @return La date de création du compte
     */
    public String getDateCreation() {
        return dateCreation;
    }

    /**
     * Définit la date de création du compte
     * 
     * @param dateCreation La nouvelle date de création
     */
    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }

    /**
     * Récupère le type de compte
     * 
     * @return Le type de compte (COURANT ou EPARGNE)
     */
    public String getType() {
        return type;
    }

    /**
     * Définit le type de compte
     * 
     * @param type Le nouveau type de compte
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Représentation textuelle du compte pour le débogage
     * 
     * @return Chaîne de caractères décrivant le compte
     */
    @Override
    public String toString() {
        return "Compte{" +
                "id='" + id + '\'' +
                ", solde=" + solde +
                ", dateCreation='" + dateCreation + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
