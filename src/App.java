import java.util.Scanner;

import entity.Attache;
import entity.Etudiant;
import entity.RP;
import entity.Utilisateur;
import service.UtilisateurService;
import view.ControlSaisie;
import view.EtudiantView;
import view.RPView;

public class App {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws Exception {

        RP rp = new RP();
        rp.setLogin("rp@gmail.com");
        rp.setMotPasse("rp123");

        Attache att = new Attache();
        att.setLogin("attache@gmail.com");
        att.setMotPasse("att123");

        Etudiant etu = new Etudiant();
        etu.setLogin("etu@gmail.com");
        etu.setMotPasse("etu123");


        UtilisateurService.ajouterUtilisateur(rp);
        UtilisateurService.ajouterUtilisateur(att);
        UtilisateurService.ajouterUtilisateur(etu);

        menuPrincipal();

    }




    public static void menuPrincipal() {
        int choix = -1;
        do {
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1. Se connecter en tant que Responsable Pédagogique (RP)");
            System.out.println("2. Se connecter en tant qu'Attaché");
            System.out.println("3. Se connecter en tant qu'Étudiant");
            System.out.println("4. Quitter");
    
          
            String saisie;
            do {
                System.out.print("Faites un choix : ");
                saisie = scanner.nextLine();
            } while (!saisie.matches("[1-4]"));  
    
            choix = Integer.parseInt(saisie);
    
            switch (choix) {
                case 1:
                    String loginRP = ControlSaisie.saisieChaine("Entrer votre email");
                    String mdpRP = ControlSaisie.saisieChaine("Entrer le mot de passe");
    
                    Utilisateur utilisateurRP = UtilisateurService.connexion(loginRP, mdpRP);
                    if (utilisateurRP instanceof RP) {
                        RPView.menuRP();   
                    } else {
                        System.out.println("Identifiants incorrects ou rôle non autorisé !");
                    }
                    break;
    
                case 2:
                    String loginAtt = ControlSaisie.saisieChaine("Entrer votre email");
                    String mdpAtt = ControlSaisie.saisieChaine("Entrer le mot de passe");
    
                    Utilisateur utilisateurAtt = UtilisateurService.connexion(loginAtt, mdpAtt);
                    if (utilisateurAtt instanceof Attache) {
                        view.AttacheView.menuAttache(); 
                    } else {
                        System.out.println("Identifiants incorrects ou rôle non autorisé !");
                    }
                    break;
    
                case 3:
                    String loginEtu = ControlSaisie.saisieChaine("Entrer votre email");
                    String mdpEtu = ControlSaisie.saisieChaine("Entrer le mot de passe");
    
                    Utilisateur utilisateurEtu = UtilisateurService.connexion(loginEtu, mdpEtu);
                    if (utilisateurEtu instanceof Etudiant) {
                        EtudiantView.menuEtudiant((Etudiant) utilisateurEtu);
                    } else {
                        System.out.println("Identifiants incorrects ou rôle non autorisé !");
                    }
                    break;
    
                case 4:
                    System.out.println("Déconnexion...");
                    break;
            }
    
        } while (choix != 4);
    }

}
