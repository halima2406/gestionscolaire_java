package view;

import java.util.ArrayList;
import java.util.Scanner;

import entity.AnneeScolaire;
import entity.Classe;
import entity.Demande;
import entity.Filiere;
import entity.Inscription;
import entity.Niveau;
import entity.Module;
import entity.Professeur;
import entity.Sexe;
import entity.StatutInscription;
import entity.Traitement;
import service.ClasseService;
import service.DemandeService;
import service.InscriptionService;
import service.ModuleService;
import service.ProfesseurService;
import service.RPService;

public class RPView {

    private static Scanner scanner = new Scanner(System.in);

    public static void menuRP(){
        int choix;
        do {
            System.out.println("\n===== MENU RP =====");
            System.out.println("1. Créer une classe");
            System.out.println("2. Lister les classes");
            System.out.println("3. Ajouter un professeur");
            System.out.println("4. Ajouter un module");
            System.out.println("5. Affecter un module à un professeur");
            System.out.println("6. Traiter une demande");
            System.out.println("7. Consulter les statistiques");
            System.out.println("8. Déconnexion");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("Libellé de la classe : ");
                    String libelle = scanner.nextLine();
                    int type;
                    do {
                        System.out.println("Choisir la filière :");
                        System.out.println("1- GLRS");
                        System.out.println("2- MAE");
                        System.out.println("3- ETSE");
                        System.out.println("4- CPD");
                        System.out.println("5- CDSD");
                        System.out.println("6- IAGE");
                        System.out.print("Faites un choix : ");

                        type=scanner.nextInt();
                        
                    } while (type!=1 && type!=2 && type!=3 && type!=4 && type!=5 && type!=6);

                    Filiere filiere = Filiere.searchOptionByValue(type); 




                    int niv;
                    do {
                        System.out.println("Choisir le niveau :");
                        System.out.println("1- L1");
                        System.out.println("2- L2");
                        System.out.println("3- L3");
                        System.out.print("Faites un choix : ");
                        niv = scanner.nextInt();
                    } while (niv!=1 && niv!=2 && niv!=3);

                    Niveau niveau = Niveau.searchOptionByValue(niv); 


                    Classe classe = new Classe();
                    classe.setLibelle(libelle);
                    classe.setFiliere(filiere);
                    classe.setNiveau(niveau);

                    
                    if (ClasseService.ajouterClasse(classe)) {
                        System.out.println("Classe ajouté avec succès !"); 
                    }

                    break;

                case 2:
                    System.out.println("=== Liste des classes ===");
                    ArrayList<Classe> classes = ClasseService.getClasses();

                    if (classes.isEmpty()) {
                        System.out.println("Aucune classe disponible pour l'instant.");
                    } else {
                        for (Classe c : classes) {
                            System.out.println("ID: " + c.getIdClasse()
                                + " | Libellé: " + c.getLibelle()
                                + " | Filière: " + c.getFiliere()
                                + " | Niveau: " + c.getNiveau());
                        }
                    }
                    break;
                case 3:
                    System.out.println("=== Ajouter un professeur ===");
    
                    String nomComplet=ControlSaisie.saisieChaine("Entrer le nom complet du professeur : ");
                    String grade = ControlSaisie.saisieChaine("Entrer le grade du professeur : ");
                    Professeur professeur = new Professeur();
                    professeur.setLibelle(nomComplet);
                    professeur.setGarde(grade);


                    String libelleModule = ControlSaisie.saisieChaine("Libellé du module à lui affecter : ");
                    Module module = ModuleService.trouverModuleParLibelle(libelleModule);

                    if (module == null) {
                        System.out.println("Le module n'existe pas encore. Veuillez d'abord l'ajouter via l'option 4 du menu.");
                        break;
                    }

                    if (RPService.ajouterProfesseur(professeur, module)) {
                        System.out.println("Professeur ajouté avec succès !");
                    } else {
                        System.out.println("Erreur ! Le professeur n'a pas été ajouté !");
                    }
    

                    break;
            
                case 4:
                    System.out.println("=== Ajouter un module ===");
                
                    String libelleModuleAjout = ControlSaisie.saisieChaine("Entrer le Libellé du module : ");
                    
                    Module nouveauModule = new Module();
                    nouveauModule.setLibelle(libelleModuleAjout);
                
                    boolean estAjoute = RPService.ajouterModule(nouveauModule);
                
                    if (estAjoute) {
                        System.out.println("Module ajouté avec succès !");
                    } else {
                        System.out.println("Le module existe déjà ou une erreur s'est produite.");
                    }

                    break;
                       
                case 5:
                    System.out.println("=== Affecter un module à un professeur ===");
                
                    System.out.println("Liste des professeurs :");
                    for (int i=0;i<ProfesseurService.listerProfesseurs().size();i++) {
                        System.out.println("ID: " + ProfesseurService.listerProfesseurs().get(i).getId() + " | Nom : " + ProfesseurService.listerProfesseurs().get(i).getLibelle());
                    }
                
                    System.out.print("Entrez l'ID du professeur : ");
                    int idProf = scanner.nextInt();
                    scanner.nextLine(); 
                
                    Professeur prof = ProfesseurService.trouverProfesseurParId(idProf);
                    if (prof == null) {
                        System.out.println("Professeur introuvable !");
                        break;
                    }
                
                    
                    System.out.println("Liste des modules :");
                    for (Module m : ModuleService.listerModules()) {
                        System.out.println("- " + m.getLibelle());
                    }
                
                    String libelleForModule = ControlSaisie.saisieChaine("Entrez le libellé du module à affecter : ");
                    Module moduleAffecter = ModuleService.trouverModuleParLibelle(libelleForModule);
                
                    if (moduleAffecter == null) {
                        System.out.println(" Module introuvable !");
                        break;
                    }
                
                    if (RPService.affecterModuleAProfesseur(prof, moduleAffecter)) {
                        System.out.println("Module affecté avec succès !");
                    } else {
                        System.out.println("Ce module est déjà affecté à ce professeur.");
                    }
                
                    break;
                
                
                
                case 6:
                    System.out.println("=== Traitement des demandes ===");
                
                    boolean aAfficher = false;
                
                    for (int i=0;i<DemandeService.getDemandes().size();i++) {
                        if (DemandeService.getDemandes().get(i).getTraitement() == null) {
                            System.out.println("Matricule: " + DemandeService.getDemandes().get(i).getEtudiant().getMatricule()
                                    + " | Nom: " + DemandeService.getDemandes().get(i).getEtudiant()
                                    + " | Motif: " + DemandeService.getDemandes().get(i).getMotif()
                                    + " | Date: " + DemandeService.getDemandes().get(i).getDate());
                            aAfficher = true;
                        }
                    }
                
                    if (!aAfficher) {
                        System.out.println("Aucune demande.");
                        break;
                    }
                
                    String matricule = ControlSaisie.saisieChaine("Entrez la matricule de l'étudiant concerné : ");
                
                    Demande demandeATraiter = null;
                
                    for (int i=0;i<DemandeService.getDemandes().size();i++) {
                        if (DemandeService.getDemandes().get(i).getEtudiant().getMatricule().equalsIgnoreCase(matricule) && DemandeService.getDemandes().get(i).getTraitement() == null) {
                            demandeATraiter = DemandeService.getDemandes().get(i);
                            break;
                        }
                    }
                
                    if (demandeATraiter == null) {
                        System.out.println("Aucune demande trouvée pour cette matricule ou déjà traitée.");
                        break;
                    }
                
                    System.out.println("Choisissez le traitement :");
                    System.out.println("1. Acceptée");
                    System.out.println("2. Refusée");
                
                    int choixTraitement = scanner.nextInt();
                    scanner.nextLine();
                
                    Traitement traitement = null;
                    if (choixTraitement == 1) {
                        traitement = Traitement.ACCEPTER;
                    } else if (choixTraitement == 2) {
                        traitement = Traitement.REFUSEE;
                    } else {
                        System.out.println("Choix invalide.");
                        break;
                    }
                
                    RPService.changerEtatDemande(demandeATraiter, traitement);
                    System.out.println("Demande traitée avec succès !");
                    break;
                case 7:
                    System.out.println("\n=== Statistiques des inscriptions ===");

                    ArrayList<Inscription> inscriptions = InscriptionService.getAllInscriptions();
                    ArrayList<AnneeScolaire> annees = new ArrayList<>();

                    for (int i=0;i<inscriptions.size();i++) {
                        AnneeScolaire a = inscriptions.get(i).getAnneeScolaire();
                        boolean deja = false;
                        for (int j=0;j<annees.size();j++) {
                            if (annees.get(j).getAnnee() == a.getAnnee()) {
                                deja = true;
                                break;
                            }
                        }
                        if (!deja) {
                            annees.add(a);
                        }
                    }

                    for (int i=0;i<annees.size();i++) {
                        int total = 0, nbF = 0, nbM = 0, nbSuspenduAnnule = 0;
                        for (int j=0;j<inscriptions.size();j++) {
                            if (inscriptions.get(j).getAnneeScolaire().getAnnee() == annees.get(i).getAnnee()) {
                                total++;
                                if (inscriptions.get(j).getEtudiant().getSexe() == Sexe.FEMININ){
                                    nbF++;
                                } 
                                if (inscriptions.get(j).getEtudiant().getSexe() == Sexe.MASCULIN) {
                                    nbM++;
                                }

                                if (inscriptions.get(j).getStatutInscription() == StatutInscription.SUSPENDUE) {
                                    nbSuspenduAnnule++;
                                }
                            }
                        }
                        System.out.println("- Année " + annees.get(i).getAnnee() + "-" + (annees.get(i).getAnnee() + 1));
                        System.out.println("  Total : " + total + " | Filles : " + nbF + " | Garçons : " + nbM + " | Suspendus : " + nbSuspenduAnnule);
                    }

                    
                    System.out.println("\n=== Effectif par classe ===");
                    for (int i=0;i<ClasseService.getClasses().size();i++) {
                        int total = 0, nbF = 0, nbM = 0;
                        for (int j=0;j<inscriptions.size();j++) {
                            if (inscriptions.get(j).getClasse().getIdClasse() == ClasseService.getClasses().get(i).getIdClasse()) {
                                total++;
                                if (inscriptions.get(j).getEtudiant().getSexe() == Sexe.FEMININ) {
                                    nbF++;
                                }
                                ;
                                if (inscriptions.get(j).getEtudiant().getSexe() == Sexe.MASCULIN) {
                                    nbM++;
                                }

                            }
                        }
                        System.out.println("- Classe " + ClasseService.getClasses().get(i).getLibelle() + " :");
                        System.out.println("  Total : " + total + " | Filles : " + nbF + " | Garçons : " + nbM);
                    }
                    
                    break;
                case 8:
                    System.out.println("Déconnexion...");
                    break;
                default:
                    System.out.println("Choix invalide !");
                    break;
            }

        } while (choix != 8);
    }
}
