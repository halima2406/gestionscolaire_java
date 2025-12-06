package entity;

import java.time.LocalDate;

public class AnneeScolaire {
    private int id,annee;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private LocalDate dateLimiteInscription ;


    private static int cpt = 0;


    public static int getCpt() {
        return cpt;
    }

    public AnneeScolaire(int annee){
        cpt++;
        id=cpt;

        this.annee=annee;
        dateDebut = LocalDate.of(annee, 10, 1);
        dateFin=LocalDate.of(annee + 1, 7, 31);
        dateLimiteInscription = LocalDate.of(annee + 1, 2, 1);
        
    
        
    }

    public int getId() {
        return id;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDate getDateLimiteInscription() {
        return dateLimiteInscription;
    }

    public void setDateLimiteInscription(LocalDate dateLimiteInscription) {
        this.dateLimiteInscription = dateLimiteInscription;
    }


     
    @Override
    public String toString() {
        return "Année scolaire " + annee + "-" + (annee + 1) +
            " (Début: " + dateDebut +
            ", Fin: " + dateFin +
            ", Limite inscription: " + dateLimiteInscription + ")";
    }


    public boolean estEncoreOuverte() {
        return LocalDate.now().isBefore(dateLimiteInscription);
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AnneeScolaire other = (AnneeScolaire) obj;
        return this.annee == other.annee;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(annee);
}
        
    
    
}
