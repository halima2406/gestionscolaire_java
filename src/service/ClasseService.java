package service;

import java.util.ArrayList;
import entity.Classe;
import entity.Filiere;
import entity.Niveau;

public class ClasseService {
    private static ArrayList<Classe> classes=new ArrayList<>();

    public static ArrayList<Classe> getClasses() {
        return classes;


    }

    private static boolean classeExiste(Classe nouvelle) {
        for (int i=0;i<classes.size();i++) {
            if (classes.get(i).getLibelle().equalsIgnoreCase(nouvelle.getLibelle()) && classes.get(i).getFiliere() == nouvelle.getFiliere() && classes.get(i).getNiveau()==nouvelle.getNiveau()) {
                return true;
            }
        }
        return false;
    }

    public static boolean ajouterClasse(Classe classe) {
        if (classe != null && !classeExiste(classe)) {
            classes.add(classe);
            return true;
        }
        return false;
    }

    public static Classe trouverClasseParId(int id) {
        for (int i=0;i<classes.size();i++) {
            if (classes.get(i).getIdClasse()==id) {
                return classes.get(i);
            }
        }
        return null;
    }

    public static ArrayList<Classe> trouverParNiveau(Niveau niveau) {
        ArrayList<Classe> listClasse = new ArrayList<>();
        for (int i=0;i<classes.size();i++) {
            if (classes.get(i).getNiveau()==niveau) {
                listClasse.add(classes.get(i));
            }
        }
        return listClasse;
    }

    public static ArrayList<Classe> trouverParFiliere(Filiere filiere) {
        ArrayList<Classe> listClasse = new ArrayList<>();
        for (int i=0;i<classes.size();i++) {
            if (classes.get(i).getFiliere()==filiere) {
                listClasse.add(classes.get(i));
            }
        }
        return listClasse;
    }

    public static ArrayList<Classe> trouverParFiliereEtNiveau(Filiere filiere, Niveau niveau) {
        ArrayList<Classe> resultats = new ArrayList<>();
        for (int i=0;i<classes.size();i++) {
            if (classes.get(i).getFiliere() == filiere && classes.get(i).getNiveau() == niveau) {
                resultats.add(classes.get(i));
            }
        }
        return resultats;
    }


}
