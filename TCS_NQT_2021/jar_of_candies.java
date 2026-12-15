//package TCS_NQT_2021;

import java.util.Scanner;

public class jar_of_candies {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int candie=10;
        int k=5;
        int ordered=sc.nextInt();
    if(ordered>=5|| ordered<=0) System.out.println("invalid input");
    else if(candie-ordered <=5){
    System.out.println("NUMBER OF CANDIES SOLD:"+ordered);
    System.out.println("TOTAL NUMBER OD CANDIES AVAILABLE:"+(candie+ordered));
    }   else System.out.println("NUMBER OF CANDIES SOLD:"+ordered+"\nTOTAL NUMBER OF CANDIES AVAILABLE:"+candie);
  
    }
}
