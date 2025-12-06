package entity;

public enum Sexe {
    MASCULIN(1),
    FEMININ(2);

    private int value;

    public int getValue(){
        return value;
    }

    private Sexe(int value){
        this.value=value;
    }

    public static Sexe searchOptionByValue(int v){
        Sexe[] options=Sexe.values();
        for(int i=0;i<=options.length;i++){
            if (options[i].getValue()==v) {
                return options[i];
            }
        }
        return null;
    }


    
}
