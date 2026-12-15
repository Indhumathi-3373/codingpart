package TCS_NQT_2025;

import java.util.Scanner;

public class Nth_prime {
   public static boolean isPrime(int num){
     if(num<2) return false;
     for(int i=2;i*i<=num;i++){
        if(num%i==0) return false;
     }
     return true;
   }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int num2=sc.nextInt();
        int max=Math.max(num,num2);
        int arr[]=new int[max];
        int j=0;
        for(int i=2;j<max;i++){
            if(isPrime(i)){
               arr[j]=i;
               j++;
            }
        }
        int res=(arr[num-1]*arr[num2-1])-1;
        System.out.println(res);
    }
}
