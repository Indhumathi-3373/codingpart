package TCS_NQT_2026;

import java.util.HashSet;
import java.util.Scanner;
public class hot_balloon_weight {
	    public static void main(String[] args) {
	        Scanner sc=new Scanner(System.in);
	        int n=sc.nextInt();
	        int maxWeight=sc.nextInt();
	        int totalWeight=0;
	        int count=0;
	        for(int i=0;i<n;i++){
	         int w=sc.nextInt();
          if(totalWeight+w<=maxWeight){
	            totalWeight+=w;
            count++;
          }else{
            System.out.println(count);return;
          }
	        }
	        System.out.println(count);
	    }
}