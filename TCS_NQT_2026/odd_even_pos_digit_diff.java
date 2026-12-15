package TCS_NQT_2026;

import java.util.Scanner;

public class odd_even_pos_digit_diff {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int org = n;
        // int count = 0;

        // while (n != 0) {
        //     count++;
        //     n /= 10;
        // }

        // String[] arr = new String[count];
        // int i = arr.length - 1;
        // while (org != 0) {
        //     int rem = org % 10;
        //     arr[i] = Integer.toString(rem);
        //     i--;
        //     org /= 10;
        // }

        // int odd = 0;
        // int even = 0;
        // for (i = 0; i < arr.length; i++) {
        //     if (i % 2 == 0) {
        //         odd += Integer.parseInt(arr[i]);
        //     } else {
        //         even += Integer.parseInt(arr[i]);
        //     }
        // }

        // int diff = Math.abs(odd - even);
        // System.out.println(diff);

        String s=sc.next();
        int odd=0;
        int even=0;
        for(int i=0;i<s.length();i++){
            int digit=s.charAt(i)-'0'; //changing str to int through unicode. 0 has 48 1-49,2-50
            if(i%2==0) odd+=digit;
            else even+=even;
        }
        System.out.println(Math.abs(odd-even));
    }
}
