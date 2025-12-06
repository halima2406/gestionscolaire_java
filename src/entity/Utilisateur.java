package entity;

public abstract class Utilisateur {
    private int id;
    private String login,nom,prenom,motPasse;
   

    private static int cpt=0;


    public static int getCpt() {
        return cpt;
    }

    protected Utilisateur(){
        cpt++;
        id=cpt;

    }
    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getMotPasse() {
        return motPasse;
    }

    public void setMotPasse(String motPasse) {
        this.motPasse = motPasse;
    }

    

}
