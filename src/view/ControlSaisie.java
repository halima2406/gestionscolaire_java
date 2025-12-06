package view;

import java.util.Scanner;

public class ControlSaisie {
    private static Scanner scanner=new Scanner(System.in);


    public static String saisieChaine(String mess){
        String ch;
        do {
            System.out.println(mess);
            ch=scanner.nextLine();
        } while (ch.equals(""));
        return ch;
    }

    public static int saisieAnnnee(String mess){
        int a;
        do {
            System.out.println(mess);
            a=scanner.nextInt();
        } while (a <= 0 || a >= 2025);
        return a;
    }

    

}
