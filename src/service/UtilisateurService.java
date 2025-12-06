package service;

import java.util.ArrayList;

import entity.Utilisateur;

public class UtilisateurService {
    private static ArrayList<Utilisateur> utilisateurs =new ArrayList<>();

    public static ArrayList<Utilisateur> getAllUtilisateur(){
        return utilisateurs;
    }

    public static boolean ajouterUtilisateur(Utilisateur utilisateur){
        if (utilisateur!=null && !utilisateurs.contains(utilisateur)) {
            utilisateurs.add(utilisateur);
            return true;
        }
        return false;
    }

    public static Utilisateur trouverUlUtilisateurParId(int id){
        for(int i=0;i<utilisateurs.size();i++){
            if (utilisateurs.get(i).getId()==id) {
                return utilisateurs.get(i);
            }
        }
        return null;
    }



    public static Utilisateur connexion(String login, String mdp) {
        for (int i=0;i<utilisateurs.size();i++) {
            if (utilisateurs.get(i).getLogin().equals(login) && utilisateurs.get(i).getMotPasse().equals(mdp)) {
                return utilisateurs.get(i);
            }
        }
        return null;
    }

   
}
