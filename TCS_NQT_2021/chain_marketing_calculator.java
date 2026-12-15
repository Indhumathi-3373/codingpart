//package TCS_NQT_2021;

import java.util.Scanner;

public class chain_marketing_calculator{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String parent=sc.nextLine();
        String flag=sc.nextLine();
        String[] str=sc.nextLine().trim().split(",");
        if(flag.equalsIgnoreCase("N")) System.out.println("TOTAL MEMBERS : 1\nCOMMISION DETAILS 250 INR");
        else{
            System.out.println("TOTAL MEMBERS +"+(1+str.length));
            System.out.println("COMMISION DETAILS"+"\n"+parent+":"+str.length*500);
            for(int i=0;i<str.length;i++){
                System.out.println(str[i]+": 250 INR");
            }

        }
    }
}