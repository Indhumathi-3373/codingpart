//package TCS_NQT_2021;

import java.util.Scanner;

public class odd_even_pos_diff {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int odd=0;
        int even=0;
        for(int i=0;i<s.length();i++){
            int digit=s.charAt(i)-'0'; //changing str to int through unicode. 0 has 48 1-49,2-50
            if(i%2==0) odd+=digit;
            else even+=digit;
        }
        System.out.println(Math.abs(odd-even));
    }
}
