package TCS_NQT_2026;
import java.util.*;
public class transaction_monitoring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int Transactions=sc.nextInt();
        HashSet<String> set=new HashSet<>();
        int prevTimeStamp=-1;
        for(int i=0;i<Transactions;i++){
            String sender=sc.nextLine();
            String receiver=sc.nextLine();
            int timeStamp=sc.nextInt();
            int amount=sc.nextInt();
            String pair=sender+"-"+receiver;
            if(set.contains(pair)){
                System.out.println("Error: Duplicate Transaction");return;
            }
            set.add(pair);
            if(i>0){
                int diff=timeStamp-prevTimeStamp;
                if(diff>60){
                    System.out.println("Fraud Detected");return;
                }
            }
            prevTimeStamp=timeStamp;
        }
        System.out.println("All Transactions Valid");
    }
}
