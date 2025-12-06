package entity;

public enum Traitement {
    ACCEPTER(1),
    EN_ATTENTE(2),
    REFUSEE(3);


    private int values;

    public int getValue(){
        return values;
    }

    private Traitement(int values){
        this.values=values;
    }


    public static Traitement searchOptionByValue(int value){
        Traitement[] options=Traitement.values();
        for(int i=0;i<=options.length;i++){
            if(options[i].getValue()==value){
                return options[i];
            }
        }
        return null;
    }

}
