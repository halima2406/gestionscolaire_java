package service;

import java.util.ArrayList;

import entity.AnneeScolaire;
import entity.Classe;
import entity.Etudiant;
import entity.Inscription;
import entity.StatutInscription;

public class InscriptionService {
    private static ArrayList<Inscription> inscriptions = new ArrayList<>();

    public static ArrayList<Inscription> getAllInscriptions() {
        return inscriptions;
    }

    public static boolean ajouterInscription(Inscription inscription) {
        if (inscription != null && !inscriptions.contains(inscription)) {
            inscriptions.add(inscription);
            return true;
        }
        return false;
    }

    public static ArrayList<Etudiant> trouverEtudiantsParClasseEtAnnee(Classe classe, AnneeScolaire annee) {
        ArrayList<Etudiant> listEtudiants=new ArrayList<>();
        for(int i=0;i<inscriptions.size();i++){
            if (inscriptions.get(i).getClasse().equals(classe) && inscriptions.get(i).getAnneeScolaire().equals(annee)) {
                listEtudiants.add(inscriptions.get(i).getEtudiant());
            }
        }
        return listEtudiants;
    }

    public static ArrayList<Inscription> trouverInscriptionsParEtudiant(Etudiant etudiant) {
        ArrayList<Inscription> listInscription = new ArrayList<>();
        for (int i=0;i<inscriptions.size();i++) {
            if (inscriptions.get(i).getEtudiant().equals(etudiant) && inscriptions.get(i).getStatutInscription().equals(StatutInscription.VALIDE)){
                listInscription.add(inscriptions.get(i));
            }
        }
        return listInscription;
    }

    public static boolean estDejaInscrit(Etudiant etudiant, AnneeScolaire annee) {
        for (int i=0;i<inscriptions.size();i++) {
            if (inscriptions.get(i).getEtudiant().equals(etudiant) && inscriptions.get(i).getAnneeScolaire().equals(annee)) {
                return true;
            }
        }
        return false;
    }


    public static Inscription trouverInscriptionValide(Etudiant etudiant, AnneeScolaire annee) {
        for (int i=0;i<inscriptions.size();i++) {
            if (inscriptions.get(i).getEtudiant().equals(etudiant) && inscriptions.get(i).getAnneeScolaire().equals(annee) && inscriptions.get(i).getStatutInscription() == StatutInscription.VALIDE) {
                return inscriptions.get(i);
            }
        }
        return null;
    }
    
}
