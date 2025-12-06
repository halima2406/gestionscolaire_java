package service;

import java.util.ArrayList;
import entity.Etudiant;

public class EtudiantService {

    private static ArrayList<Etudiant> etudiants = new ArrayList<>();
    private static int compteurMatricule = 0;


    private EtudiantService(){

    }

    public static ArrayList<Etudiant> getEtudiants() {
        return etudiants;
    }

    public static String genererMatricule(int annee) {
        compteurMatricule++;
        return String.format("ISM%d-%04d", annee, compteurMatricule);
    }

    

    public static Etudiant rechercherParMatricule(String matricule) {
        for (int i=0;i<etudiants.size();i++) {
            if (etudiants.get(i).getMatricule().equals(matricule)) {
                return etudiants.get(i);
            }
        }
        return null;
    }

    public static void addEtudiant(Etudiant etudiant) {
        etudiants.add(etudiant);
    }

    public static boolean ajouterEtudiant(Etudiant etudiant) {
        if (etudiant != null && rechercherParMatricule(etudiant.getMatricule()) == null) {
            etudiants.add(etudiant);
            return true;
        }
        return false;
    }


    
}
