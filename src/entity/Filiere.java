package entity;

public enum Filiere {
    GLRS (1),
    MAE (2),
    ETSE (3),
    CPD (4),
    CDSD (5),
    IAGE (6);

    private int values;

    public int getValue(){
        return values;
    }

    private Filiere(int values){
        this.values=values;
    }


    public static Filiere searchOptionByValue(int value){
        Filiere[] options=Filiere.values();
        for(int i=0;i<=options.length;i++){
            if(options[i].getValue()==value){
                return options[i];
            }
        }
        return null;
    }
}