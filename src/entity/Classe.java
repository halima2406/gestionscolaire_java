package entity;

public class Classe {
    private int idClasse;
    private String libelle;
    private Filiere filiere;
    private Niveau niveau;

    private static int cpt=0;

    public static int getCpt() {
        return cpt;
    }

    public Classe(){
        cpt++;
        idClasse=cpt;
    }

    public int getIdClasse() {
        return idClasse;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public Niveau getNiveau() {
        return niveau;
    }

    public void setNiveau(Niveau niveau) {
        this.niveau = niveau;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Classe other = (Classe) obj;
        return this.getIdClasse() == other.getIdClasse();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(this.getIdClasse());
}

    
}
