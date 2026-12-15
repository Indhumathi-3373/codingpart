package TCS_NQT_2025;

import java.util.Scanner;

public class max_subarray_k {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        int arr[]=new int[s];
        int k=sc.nextInt();
        int sum=0;
        for(int i=0;i<arr.length;i++){
          arr[i]=sc.nextInt();
        }
        int max=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        max=sum;
        int prev=0;
        for(int i=k;i<arr.length;i++){
            sum+=arr[i]-arr[prev];
            max=Math.max(max, sum);prev++;
        }
System.out.println(max);
        }
    }
