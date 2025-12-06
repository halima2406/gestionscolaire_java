package view;

import java.util.Scanner;
import entity.Demande;
import entity.Etudiant;
import service.DemandeService;
import java.time.LocalDate;
import java.util.ArrayList;

public class EtudiantView {

    private static Scanner scanner = new Scanner(System.in);

    public static void menuEtudiant(Etudiant etudiantConnecte) {
        int choix;
        do {
            System.out.println("\n===== MENU ÉTUDIANT =====");
            System.out.println("1. Faire une demande");
            System.out.println("2. Consulter mes demandes");
            System.out.println("3. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("=== Faire une demande ===");
                    String motif = ControlSaisie.saisieChaine("Entrer le motif de la demande : ");
                    LocalDate date = LocalDate.now();
                    Demande demande = new Demande();
                    demande.setMotif(motif);
                    demande.setDate(date);
                    demande.setEtudiant(etudiantConnecte);
                    
                    if (DemandeService.creerDemande(demande)) {
                        System.out.println("Demande envoyée !");
                    }
                    else{
                        System.out.println("Demande non envoyée !");
                    }
                    
                    break;

                case 2:
                    System.out.println("=== Mes demandes ===");
                    ArrayList<Demande> demandes = DemandeService.trouverDemandesParEtudiant(etudiantConnecte);
                    if (demandes.isEmpty()) {
                        System.out.println("Aucune demande trouvée.");
                    } else {
                        for (Demande d : demandes) {
                            System.out.println("Date : " + d.getDate() + " | Motif : " + d.getMotif()
                                    + " | État : " + (d.getTraitement() != null ? d.getTraitement() : "En attente"));
                        }
                    }
                    break;

                default:
                    System.out.println("Choix invalide !");
                    break;
            }

        } while (choix != 3);
    }
}