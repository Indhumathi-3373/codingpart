package TCS_NQT_2026;

import java.util.Scanner;

public class parking_charge_calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int hours=sc.nextInt();
        if(hours<=2){
            System.out.println(hours*100);
        }else if(hours<=5){
            System.out.println(200+(hours-2)*50);
        }else{
            System.out.println(350+(hours-5)*20);
        }
    }
}
