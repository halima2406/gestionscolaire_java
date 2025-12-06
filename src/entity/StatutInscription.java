package entity;

public enum StatutInscription {

    VALIDE(1),
    SUSPENDUE(2);

    private int value;

    public int getValue(){
        return value;
    }

    private StatutInscription(int value){
        this.value=value;
    }

    public static StatutInscription searchOptionByValue(int v){
        StatutInscription[] options=StatutInscription.values();
        for(int i=0;i<=options.length;i++){
            if (options[i].getValue()==v) {
                return options[i];
            }
        }
        return null;
    }


    
}
