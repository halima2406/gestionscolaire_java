package entity;

public class Module {
    private String libelle;
    private int idModule;

    public Module(){
        cpt++;
        idModule=cpt;
    }



    private static int cpt=0;

    public static int getCpt() {
        return cpt;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getIdModule() {
        return idModule;
    }
}
