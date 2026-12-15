package TCS_NQT_2025;

import java.util.Scanner;

public class euilibrium_index_leftsum_rightsum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr[]={1,1,0,1,1};
        int totalsum=0;
        int leftsum=0;
        for(int i=0;i<arr.length;i++){
            totalsum+=arr[i];
        }
        for(int i=0;i<arr.length;i++){
            int rightsum=totalsum-leftsum-arr[i];
            if(rightsum==leftsum){
                System.out.println(i);return;
            }leftsum+=arr[i];
        }
        System.out.println(-1);
    }
}
