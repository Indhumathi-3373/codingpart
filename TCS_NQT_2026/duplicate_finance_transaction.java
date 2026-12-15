package TCS_NQT_2026;

import java.util.HashSet;
import java.util.Scanner;

public class duplicate_finance_transaction{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean found=false;
        HashSet<String>set=new HashSet<>();
        for(int i=0;i<n;i++){
            String sender=sc.nextLine();
            String receiver=sc.nextLine();
            int amount=sc.nextInt();
            int timestamp=sc.nextInt();
          
            String pair=sender+"-"+receiver+"-"+amount;
            if(set.contains(pair)){
                System.out.println(sender+" "+receiver+" "+amount+" "+timestamp);
                found=true;
            }else{
                set.add(pair);
            }
        }
        if(!found){
            System.out.println("No duplicates");
        }
    }
}
