package view;

import java.util.ArrayList;
import java.util.Scanner;

import entity.AnneeScolaire;
import entity.Classe;
import entity.Etudiant;
import entity.Inscription;
import entity.Sexe;
import entity.StatutInscription;
import service.ClasseService;
import service.EtudiantService;
import service.InscriptionService;
import service.UtilisateurService;

public class AttacheView {

    private static Scanner scanner = new Scanner(System.in);

    public static void menuAttache() {
        int choix;
        do {
            System.out.println("\n===== MENU ATTACHE =====");
            System.out.println("1. Inscrire un étudiant");
            System.out.println("2. Réinscrire un étudiant");
            System.out.println("3. Lister les inscriptions d'une classe");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    System.out.println("=== Inscription d'un nouvel étudiant ===");

                    String nom = ControlSaisie.saisieChaine("Entrer le nom complet : ");
                    String adresse = ControlSaisie.saisieChaine("Entrer l'adresse : ");

                    System.out.println("Choix du sexe");
                    int ch;
                    do {
                        System.out.println("1- MASCULIN");
                        System.out.println("2- FEMININ");
                        System.out.print("Faites un choix : ");
                        ch = scanner.nextInt();
                    } while (ch != 1 && ch != 2);

                    Sexe sexe = Sexe.searchOptionByValue(ch);

                    int annee = ControlSaisie.saisieAnnnee("Entrer l'année scolaire : ");
                    scanner.nextLine(); 
                    AnneeScolaire anneeScolaire = new AnneeScolaire(annee);

                    

                    if (ClasseService.getClasses().isEmpty()) {
                        System.out.println("Aucune classe n'a encore été créée.");
                        System.out.println("Veuillez demander au Responsable Pédagogique de créer une classe avant d'inscrire un étudiant.");
                        break;
                    }

                    System.out.println("=== Liste des classes disponibles ===");
                    for (int i=0;i<ClasseService.getClasses().size();i++) {
                        System.out.println("ID: " + ClasseService.getClasses().get(i).getIdClasse()
                            + " | Libellé: " + ClasseService.getClasses().get(i).getLibelle()
                            + " | Filière: " + ClasseService.getClasses().get(i).getFiliere()
                            + " | Niveau: " + ClasseService.getClasses().get(i).getNiveau());
                    }

                    System.out.print("Choisissez une classe (ID) : ");
                    int idClasse = scanner.nextInt();
                    scanner.nextLine();

                    Classe classe = ClasseService.trouverClasseParId(idClasse);
                    if (classe == null) {
                        System.out.println("Classe introuvable.");
                        break;
                    }

                    String matricule = EtudiantService.genererMatricule(annee);
                    Etudiant etu = new Etudiant();
                    etu.setLogin(nom+"@gmail.com");
                    etu.setMotPasse("etu123");
                    etu.setNom(nom);
                    etu.setAdresse(adresse);
                    etu.setSexe(sexe);
                    etu.setMatricule(matricule);

                    UtilisateurService.ajouterUtilisateur(etu);
                    EtudiantService.ajouterEtudiant(etu);

                 
                    Inscription ins = new Inscription();
                    ins.setAnneeScolaire(anneeScolaire);
                    ins.setClasse(classe);
                    ins.setEtudiant(etu);
                    ins.setStatutInscription(StatutInscription.VALIDE);

                    if (InscriptionService.ajouterInscription(ins)) {
                        System.out.println("Inscription réussie ! Matricule : " + matricule);
                    } else {
                        System.out.println("Échec de l'inscription.");
                    }
                    break;

                case 2:
                    System.out.println("=== Réinscription ===");

                    String mat = ControlSaisie.saisieChaine("Matricule de l'étudiant : ");
                    Etudiant etudiant = EtudiantService.rechercherParMatricule(mat);

                    if (etudiant == null) {
                        System.out.println("Étudiant introuvable.");
                        break;
                    }

                    System.out.print("Entrer l'année scolaire : ");
                    int an = scanner.nextInt();
                    scanner.nextLine();
                    AnneeScolaire anneeR = new AnneeScolaire(an);

                    if (InscriptionService.estDejaInscrit(etudiant, anneeR)) {
                        System.out.println("Étudiant déjà inscrit pour cette année.");
                        break;
                    }

                    System.out.println("Liste des classes :");
                    for (int i =0;i<ClasseService.getClasses().size();i++) {
                        System.out.println(ClasseService.getClasses().get(i).getIdClasse() + " - " + ClasseService.getClasses().get(i).getLibelle());
                    }


                    System.out.print("ID de la classe : ");
                    int idC = scanner.nextInt();
                    Classe classeR = ClasseService.trouverClasseParId(idC);

                    if (classeR == null) {
                        System.out.println("Classe introuvable.");
                        break;
                    }

                    Inscription insc = new Inscription();
                    insc.setAnneeScolaire(anneeR);
                    insc.setClasse(classeR);
                    insc.setEtudiant(etudiant);
                    insc.setStatutInscription(StatutInscription.VALIDE);

                    if (InscriptionService.ajouterInscription(insc)) {
                        System.out.println("Réinscription réussie !");
                    }
                    break;

                case 3:
                    System.out.println("=== Liste des étudiants d'une classe ===");
                    System.out.print("Année scolaire : ");
                    int ann = scanner.nextInt();
                    scanner.nextLine();
                    AnneeScolaire as = new AnneeScolaire(ann);

                    System.out.println("Liste des classes :");
                    for (int i=0;i<ClasseService.getClasses().size();i++) {
                        System.out.println(ClasseService.getClasses().get(i).getIdClasse() + " - " + ClasseService.getClasses().get(i).getLibelle());
                    }
                    System.out.print("ID de la classe : ");
                    int idCl = scanner.nextInt();

                    Classe cl = ClasseService.trouverClasseParId(idCl);

                    if (cl == null) {
                        System.out.println("Classe introuvable.");
                        break;
                    }

                    ArrayList<Etudiant> etudiants = InscriptionService.trouverEtudiantsParClasseEtAnnee(cl, as);
                    if (etudiants.isEmpty()) {
                        System.out.println("Aucun étudiant trouvé.");
                    } else {
                        for (Etudiant e : etudiants) {
                            System.out.println("Matricule: " + e.getMatricule() + " | Nom: " + e.getNom() + " | Adresse: " + e.getAdresse());
                        }
                    }
                    break;
                default:
                    
                    break;
            }

        } while (choix != 4);
    }
}

