package entity;

import java.time.LocalDate;

public class Inscription {

    private int idInscription;
    private LocalDate dateInscription=LocalDate.now();
    private StatutInscription statutInscription;
    private Etudiant etudiant;
    private Classe classe;
    private AnneeScolaire anneeScolaire;


   
    private static int cpt=0;

    public static int getCpt() {
        return cpt;
    }

    public Inscription(){
        cpt++;
        idInscription=cpt;
    }

    public int getIdInscription() {
        return idInscription;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public StatutInscription getStatutInscription() {
        return statutInscription;
    }

    public void setStatutInscription(StatutInscription statutInscription) {
        this.statutInscription = statutInscription;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Classe getClasse() {
        return classe;
    }

    public void setClasse(Classe classe) {
        this.classe = classe;
    }

    public AnneeScolaire getAnneeScolaire() {
        return anneeScolaire;
    }

    public void setAnneeScolaire(AnneeScolaire anneeScolaire) {
        this.anneeScolaire = anneeScolaire;
    }

    
}
