package TCS_NQT_2026;

import java.util.Scanner;

public class gym_charge {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int month=sc.nextInt();
        if(month>12 || month<=0){
            System.out.println("invalid input");
        }else if(month==1){
            System.out.println("Cost :"+2000);
        }else if(month<=3){
            System.out.println("Cost :"+5000);
        }else if(month<=6){
            System.out.println("Cost :"+9000);
        }else if(month>6){
            System.out.println("Cost :"+15000);
        }
    }
}
