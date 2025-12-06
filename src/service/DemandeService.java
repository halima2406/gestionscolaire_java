package service;

import java.util.ArrayList;

import entity.Demande;
import entity.Etudiant;
import entity.Traitement;

public class DemandeService {
    private static ArrayList<Demande> demandes = new ArrayList<>();

    public static ArrayList<Demande> getDemandes() {
        return demandes;
    }

    public static ArrayList<Demande> trouverDemandesParEtudiant(Etudiant etudiant) {
        ArrayList<Demande> resultats = new ArrayList<>();
        for (int i=0;i<demandes.size();i++) {
            if (demandes.get(i).getEtudiant().equals(etudiant)) {
                resultats.add(demandes.get(i));
            }
        }
        return resultats;
    }

    public static ArrayList<Demande> trouverDemandesParEtat(Etudiant etudiant, Traitement etat) {
        ArrayList<Demande> listDemandes = new ArrayList<>();
        for (int i=0;i<demandes.size();i++) {
            if (demandes.get(i).getEtudiant().equals(etudiant) && demandes.get(i).getTraitement() == etat) {
                listDemandes.add(demandes.get(i));
            }
        }
        return listDemandes;
    }

    public static ArrayList<Demande> trouverDemandesParMatricule(String matricule) {
        ArrayList<Demande> listDemandes = new ArrayList<>();
        for (int i=0;i<demandes.size();i++) {
            if (demandes.get(i).getEtudiant().getMatricule().equalsIgnoreCase(matricule)) {
                listDemandes.add(demandes.get(i));
            }
        }
        return listDemandes;
    }

    public static boolean creerDemande(Demande demande) {
        if (demande != null) {
            demandes.add(demande);
            return true;
        }
        return false;
    }
    

    public static void changerEtatDemande(Demande demande, Traitement traitement) {
        if (demande != null && traitement != null) {
            demande.setTraitement(traitement);
        }
    }
}
