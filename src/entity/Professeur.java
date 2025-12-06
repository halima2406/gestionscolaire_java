package entity;

import java.util.ArrayList;
import java.util.List;


public class Professeur {
    private String libelle,garde;
    private ArrayList<Module> modules = new ArrayList<>();

    private int id;

    private static int cpt=0;

    public static int getCpt() {
        return cpt;
    }

    public Professeur(){
        cpt++;
        id=cpt;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getGarde() {
        return garde;
    }

    public void setGarde(String garde) {
        this.garde = garde;
    }

    public int getId() {
        return id;
    }

    public List<Module> getModules() {
        return modules;
    }

    public void ajouterModule(Module m) {
        if (m != null && !modules.contains(m)) {
            modules.add(m);
        }
    }

    
}
