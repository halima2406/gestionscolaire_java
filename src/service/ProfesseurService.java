package service;

import java.util.ArrayList;

import entity.Module;
import entity.Professeur;

public class ProfesseurService {

    private static ArrayList<Professeur> professeurs = new ArrayList<>();

    public static ArrayList<Professeur> listerProfesseurs() {
        return professeurs;
    }

    public static boolean ajouterProfesseur(Professeur prof) {
        if (prof != null && !professeurs.contains(prof)) {
            professeurs.add(prof);
            return true;
        }
        return false;
    }

    public static Professeur trouverProfesseurParId(int id) {
        for (int i = 0; i < professeurs.size(); i++) {
            if (professeurs.get(i).getId() == id) {
                return professeurs.get(i);
            }
        }
        return null;
    }

    public static boolean ajouterModuleAuProf(Professeur prof, Module module) {
        if (prof != null && module != null) {
            prof.ajouterModule(module);
            return true; 
        }
        return false;
    }

    public static ArrayList<Module> listerModulesParProf(Professeur prof) {
        return new ArrayList<>(prof.getModules()); 
    }


    public static ArrayList<Professeur> trouverProfesseursParModule(Module module) {
        ArrayList<Professeur> resultats = new ArrayList<>();
        if (module != null) {
            for (int i = 0; i < professeurs.size(); i++) {
                if (professeurs.get(i).getModules().contains(module)) {
                    resultats.add(professeurs.get(i));
                }
            }
        }
        return resultats;
    }
}