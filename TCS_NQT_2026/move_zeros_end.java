package TCS_NQT_2026;

import java.util.Scanner;

public class move_zeros_end {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int nums[]={0,2,0,4,2,0,0,6};
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
              int temp=nums[i];
              nums[i]=nums[j];
              nums[j]=temp;
                j++;
            }
        }
        for(int k=0;k<nums.length;k++){
           System.out.println(nums[k]);
        }
    }
}
