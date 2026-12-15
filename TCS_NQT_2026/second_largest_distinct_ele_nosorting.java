package TCS_NQT_2026;

import java.util.Scanner;

public class second_largest_distinct_ele_nosorting {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={1,10,20,10,10,20,40,34};
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>first){
                second=first;
                first=arr[i];
            }
            else if(arr[i]<first && arr[i]>second) second=arr[i];
        }
        System.out.println(second);
    }
}
