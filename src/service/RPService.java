package service;

import entity.Classe;
import entity.Demande;
import entity.Professeur;
import entity.Traitement;
import entity.Module;

public class RPService {
    

    public static boolean creerClasse(Classe classe) {
        if (classe != null) {
            ClasseService.ajouterClasse(classe);
            return true;
        }
        return false;
    }

    public static boolean ajouterProfesseur(Professeur professeur, Module module) {
        if (professeur != null && module != null) {
            ProfesseurService.ajouterProfesseur(professeur); 
            ProfesseurService.ajouterModuleAuProf(professeur, module);
            return true;
        }
        return false;
    }

    public static boolean ajouterModule(Module module) {
        if (module != null) {
            ModuleService.ajouterModule(module);  
            return true;
        }
        return false;
    }

    public static boolean affecterModuleAProfesseur(Professeur professeur, Module module) {
        if (professeur != null && module != null) {
            ProfesseurService.ajouterModuleAuProf(professeur, module);
            return true;
        }
        return false;
    }

    public static boolean changerEtatDemande(Demande demande, Traitement traitement) {
        if (demande != null && traitement != null) {
            demande.setTraitement(traitement);
            return true;
        }
        return false;
    }


}
