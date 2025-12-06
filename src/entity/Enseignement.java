package entity;

public class Enseignement {

    private Professeur professeur;
    private int idEnseignement;
    private Classe classe;
    private Module module;


    private static int cpt=0;

    public static int getCpt() {
        return cpt;
    }

    public Enseignement(){
        cpt++;
        idEnseignement=cpt;
    }

    public Enseignement(Professeur professeur, Classe classe,Module module) {
        this(); 
        this.professeur = professeur;
        this.classe = classe;
        this.module = module;
    }

    public Professeur getProfesseur() {
        return professeur;
    }

    public void setProfesseur(Professeur professeur) {
        this.professeur = professeur;
    }

    public int getIdEnseignement() {
        return idEnseignement;
    }

    public Classe getClasse() {
        return classe;
    }

    public void setClasse(Classe classe) {
        this.classe = classe;
    }

    public Module getModule() {
        return module;
    }
    
    public void setModule(Module module) {
        this.module = module;
    }


    
}
