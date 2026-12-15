package TCS_NQT_2026;

import java.util.Arrays;
import java.util.Scanner;

public class lexicographically_pair_sorting {
    //comparing pair of elements 
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        int pair[][]=new int[s][2];
        for(int i=0;i<s;i++){
            pair[i][0]=sc.nextInt();
            pair[i][1]=sc.nextInt();
        }
        Arrays.sort( pair,(a,b)->{
            if(a[0]!=b[0]) return Integer.compare(a[0], b[0]); //a[0] -> 1 b[0]-> 3 means i is smaller 
            // then 3 return -1 so java knows that we should print a first then b if (3,1) 
            // means return 1 because 3 is gratter then 1 it first print 1 then 3
            return Integer.compare(a[1], a[1]);
        });
        for(int[] p:pair){
            System.out.println(p[0]+" "+p[1]);
        }

    }
}
