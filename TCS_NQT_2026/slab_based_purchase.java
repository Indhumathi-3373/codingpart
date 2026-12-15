package TCS_NQT_2026;
import java.util.*;
public class slab_based_purchase {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        float purchase_amount=sc.nextFloat();
        float rate=0;
        if(purchase_amount<1000){
            rate=(purchase_amount/100)*5;
        }else if(purchase_amount<5000){
            rate=(purchase_amount/100)*10;
        }else if(purchase_amount>=5000){
            rate=(purchase_amount/100)*15;
        }
        System.out.printf("%.2f%n",(purchase_amount-rate));
    }
}
