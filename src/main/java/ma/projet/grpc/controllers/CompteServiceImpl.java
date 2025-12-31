package ma.projet.grpc.controllers;

import io.grpc.stub.StreamObserver;
import ma.projet.grpc.services.CompteService;
import ma.projet.grpc.stubs.*;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.stream.Collectors;

/**
 * Implémentation du service gRPC CompteService
 *
 * Cette classe implémente l'interface générée automatiquement à partir du
 * fichier
 * Protobuf CompteService.proto. Elle agit comme contrôleur gRPC et fait le lien
 * entre les appels RPC et la logique métier du service CompteService.
 *
 * Le service gRPC fournit une API typée et performante pour les opérations
 * bancaires, équivalente aux requêtes GraphQL mais avec les avantages de gRPC :
 * - Streaming bidirectionnel
 * - Performance supérieure
 * - Génération automatique de clients dans plusieurs langages
 * - Contrats d'interface stricts via Protobuf
 *
 * Toutes les méthodes suivent le pattern asynchrone de gRPC avec StreamObserver
 * pour gérer les réponses et les erreurs.
 *
 * @author Halmaoui Abdellah
 * @version 1.0
 * @since 2025
 */
@GrpcService
public class CompteServiceImpl extends CompteServiceGrpc.CompteServiceImplBase {

    /**
     * Service métier pour les opérations sur les comptes
     * Injecté automatiquement par Spring
     */
    private final CompteService compteService;

    /**
     * Constructeur avec injection de dépendances
     *
     * @param compteService Le service métier des comptes
     */
    public CompteServiceImpl(CompteService compteService) {
        this.compteService = compteService;
    }

    /**
     * Récupère tous les comptes bancaires
     *
     * Cette méthode RPC équivaut à une requête GraphQL "allComptes".
     * Elle récupère tous les comptes de la base de données et les convertit
     * en messages Protobuf pour la réponse gRPC.
     *
     * @param request          Requête vide (pas de paramètres nécessaires)
     * @param responseObserver Observer pour envoyer la réponse ou les erreurs
     */
    @Override
    public void allComptes(GetAllComptesRequest request, StreamObserver<GetAllComptesResponse> responseObserver) {
        try {
            // Récupération des comptes via le service métier
            var comptes = compteService.findAllComptes().stream()
                    .map(compte -> Compte.newBuilder()
                            .setId(compte.getId())
                            .setSolde(compte.getSolde())
                            .setDateCreation(compte.getDateCreation())
                            .setType(TypeCompte.valueOf(compte.getType()))
                            .build())
                    .collect(Collectors.toList());

            // Construction et envoi de la réponse
            responseObserver.onNext(GetAllComptesResponse.newBuilder()
                    .addAllComptes(comptes)
                    .build());
            responseObserver.onCompleted();

        } catch (Exception e) {
            // Gestion des erreurs - envoi d'une erreur gRPC
            responseObserver
                    .onError(new RuntimeException("Erreur lors de la récupération des comptes: " + e.getMessage()));
        }
    }

    /**
     * Recherche un compte bancaire par son identifiant
     *
     * Cette méthode RPC équivaut à une requête GraphQL "compteById".
     * Elle recherche un compte spécifique et retourne ses détails ou
     * une erreur si le compte n'existe pas.
     *
     * @param request          Requête contenant l'ID du compte à rechercher
     * @param responseObserver Observer pour envoyer la réponse ou les erreurs
     */
    @Override
    public void compteById(GetCompteByIdRequest request, StreamObserver<GetCompteByIdResponse> responseObserver) {
        try {
            var compte = compteService.findCompteById(request.getId());

            if (compte != null) {
                // Conversion de l'entité JPA vers le message Protobuf
                var grpcCompte = Compte.newBuilder()
                        .setId(compte.getId())
                        .setSolde(compte.getSolde())
                        .setDateCreation(compte.getDateCreation())
                        .setType(TypeCompte.valueOf(compte.getType()))
                        .build();

                // Envoi de la réponse avec le compte trouvé
                responseObserver.onNext(GetCompteByIdResponse.newBuilder()
                        .setCompte(grpcCompte)
                        .build());
                responseObserver.onCompleted();

            } else {
                // Compte non trouvé - envoi d'une erreur
                responseObserver.onError(new RuntimeException("Compte non trouvé avec ID: " + request.getId()));
            }

        } catch (Exception e) {
            responseObserver.onError(new RuntimeException("Erreur lors de la recherche du compte: " + e.getMessage()));
        }
    }

    /**
     * Calcule les statistiques de solde des comptes
     *
     * Cette méthode RPC calcule diverses statistiques sur les soldes :
     * - Nombre total de comptes
     * - Somme de tous les soldes
     * - Moyenne des soldes
     *
     * @param request          Requête vide (pas de paramètres nécessaires)
     * @param responseObserver Observer pour envoyer la réponse ou les erreurs
     */
    @Override
    public void totalSolde(GetTotalSoldeRequest request, StreamObserver<GetTotalSoldeResponse> responseObserver) {
        try {
            var comptes = compteService.findAllComptes();
            int count = comptes.size();
            float sum = 0;

            // Calcul de la somme des soldes
            for (var compte : comptes) {
                sum += compte.getSolde();
            }

            // Calcul de la moyenne (éviter division par zéro)
            float average = count > 0 ? sum / count : 0;

            // Construction du message de statistiques
            var stats = SoldeStats.newBuilder()
                    .setCount(count)
                    .setSum(sum)
                    .setAverage(average)
                    .build();

            // Envoi de la réponse avec les statistiques
            responseObserver.onNext(GetTotalSoldeResponse.newBuilder()
                    .setStats(stats)
                    .build());
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(new RuntimeException("Erreur lors du calcul des statistiques: " + e.getMessage()));
        }
    }

    /**
     * Sauvegarde un nouveau compte bancaire
     *
     * Cette méthode RPC équivaut à une mutation GraphQL "saveCompte".
     * Elle crée un nouveau compte en base de données et retourne
     * le compte créé avec son identifiant généré.
     *
     * @param request          Requête contenant les données du compte à créer
     * @param responseObserver Observer pour envoyer la réponse ou les erreurs
     */
    @Override
    public void saveCompte(SaveCompteRequest request, StreamObserver<SaveCompteResponse> responseObserver) {
        try {
            var compteReq = request.getCompte();

            // Création de l'entité JPA à partir du message Protobuf
            var compte = new ma.projet.grpc.entities.Compte();
            compte.setSolde(compteReq.getSolde());
            compte.setDateCreation(compteReq.getDateCreation());
            compte.setType(compteReq.getType().name());

            // Sauvegarde en base de données
            var savedCompte = compteService.saveCompte(compte);

            // Conversion de l'entité sauvegardée vers le message Protobuf
            var grpcCompte = Compte.newBuilder()
                    .setId(savedCompte.getId())
                    .setSolde(savedCompte.getSolde())
                    .setDateCreation(savedCompte.getDateCreation())
                    .setType(TypeCompte.valueOf(savedCompte.getType()))
                    .build();

            // Envoi de la réponse avec le compte créé
            responseObserver.onNext(SaveCompteResponse.newBuilder()
                    .setCompte(grpcCompte)
                    .build());
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(new RuntimeException("Erreur lors de la sauvegarde du compte: " + e.getMessage()));
        }
    }
}
