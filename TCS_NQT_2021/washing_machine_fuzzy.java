//package TCS_NQT_2021;

import java.util.Scanner;

public class washing_machine_fuzzy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int w=sc.nextInt();
        if(w<0) System.out.println("invalid input");
        else if(w==0) System.out.println("0 min");
        else if(w>=1 && w<=2000) System.out.println("25 min");
        else if(w>=2001 && w<=4000) System.out.println("35 min");
        else if(w>=4001 && w<=7000) System.out.println("45 min");
        else  System.out.println("overloaded");
    }
}
