package TCS_NQT_2026;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class String_balancing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String symbols=sc.nextLine();
        int diff=0;
        for(int i=0;i<symbols.length();i++){
            char c=symbols.charAt(i);
            if(c=='*') diff++;
            else if(c=='#') diff--;
        }
        System.out.println(diff);

    }
}
