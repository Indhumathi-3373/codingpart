package TCS_NQT_2025;

import java.util.HashMap;

public class subarray_sum_equalsK{ //count subarray sum equals to k
    public static void main(String args[]){
        int arr[]={1,2,3,4};
        int k=3;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int count=0;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i]; //current sum
            int prev=sum-k;
            count+=map.getOrDefault(prev, 0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        System.out.println(count);
    }
}