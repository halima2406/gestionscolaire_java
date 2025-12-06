package entity;

public enum Niveau {
    L1(1),
    l2(2),
    L3(3);

    public  int value;

    public int getValue(){
        return value;
    }

    private Niveau(int value){
        this.value=value;
    }

    public static Niveau searchOptionByValue(int v){
        Niveau[] options=Niveau.values();
        for (int i=0;i<=options.length;i++) {
            if(options[i].getValue()==v){
                return options[i];
            }
        }
        return null;
    }
    
}
