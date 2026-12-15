package TCS_NQT_2025;

import java.util.Scanner;

public class sum_of_primes {
    public static boolean isPrime(int n){
        for(int i=2;i*i<n;i++){
          if(n%i==0) return false;
        }return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int start=10;
        int end=20;
        int sum=0;
        for(int i=start;i<=end;i++){
            if(isPrime(i)){
               sum+=i;
            }
        }System.out.println(sum);
    }
}
