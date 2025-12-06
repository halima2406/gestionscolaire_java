package service;

import entity.AnneeScolaire;
import entity.Classe;
import entity.Etudiant;
import entity.Sexe;
import entity.StatutInscription;

public class StatistiqueService {

    public static int calculerEffectifParAnnee(AnneeScolaire annee) {
        int cpt = 0;
        for (int i=0;i<InscriptionService.getAllInscriptions().size();i++){
            if (InscriptionService.getAllInscriptions().get(i).getAnneeScolaire().equals(annee)) {
                cpt++;
            }
        }
        return cpt;
    }

    public static int compterParSexeParAnnee(AnneeScolaire annee, Sexe sexe) {
        int cpt = 0;
        for (int i=0;i<InscriptionService.getAllInscriptions().size();i++) {
            Etudiant e = InscriptionService.getAllInscriptions().get(i).getEtudiant();
            if (InscriptionService.getAllInscriptions().get(i).getAnneeScolaire().equals(annee) && e.getSexe() == sexe) {
                cpt++;
            }
        }
        return cpt;
    }

    public static int effectifParClasse(Classe classe, AnneeScolaire annee) {
        int cpt = 0;
        for (int i=0;i<InscriptionService.getAllInscriptions().size();i++) {
            if (InscriptionService.getAllInscriptions().get(i).getClasse().equals(classe) && InscriptionService.getAllInscriptions().get(i).getAnneeScolaire().equals(annee)) {
                cpt++;
            }
        }
        return cpt;
    }

    public static int compterSexeParClasse(Classe classe, AnneeScolaire annee, Sexe sexe) {
        int cpt = 0;
        for (int i=0;i<InscriptionService.getAllInscriptions().size();i++) {
            if (InscriptionService.getAllInscriptions().get(i).getClasse().equals(classe) && InscriptionService.getAllInscriptions().get(i).getAnneeScolaire().equals(annee) && InscriptionService.getAllInscriptions().get(i).getEtudiant().getSexe() == sexe) {
                cpt++;
            }
        }
        return cpt;
    }

    public static int nombreSuspensionParAnnee(AnneeScolaire annee) {
        int cpt = 0;
        for (int i=0;i<InscriptionService.getAllInscriptions().size();i++) {
            if (InscriptionService.getAllInscriptions().get(i).getAnneeScolaire().equals(annee)
                && (InscriptionService.getAllInscriptions().get(i).getStatutInscription() == StatutInscription.SUSPENDUE)) {
                cpt++;
            }
        }
        return cpt;
    }
}

