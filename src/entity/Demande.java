package entity;

import java.time.LocalDate;

public class Demande {
    private String motif;
    private LocalDate date=LocalDate.now();
    private Traitement traitement;
    private Etudiant etudiant;

    private static int cpt = 1; 
    private int id;


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public Demande(){
        cpt++;
        id=cpt;
    }

    
    public Etudiant getEtudiant() {
        return etudiant;
    }
    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }
    public String getMotif() {
        return motif;
    }
    public void setMotif(String motif) {
        this.motif = motif;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public Traitement getTraitement() {
        return traitement;
    }
    public void setTraitement(Traitement traitement) {
        this.traitement = traitement;
    }

   
    
}
