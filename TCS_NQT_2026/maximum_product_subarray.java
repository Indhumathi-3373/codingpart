 package TCS_NQT_2026;

import java.util.Scanner;

public class maximum_product_subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int curMax = arr[0];
        int curMin = arr[0];
        int maxProduct = arr[0];

        for (int i = 1; i < n; i++) {
            int num = arr[i];

            // If num is negative, max and min swap
            if (num < 0) {
                int temp = curMax;
                curMax = curMin;
                curMin = temp;
            }

            curMax = Math.max(num, curMax * num);
            curMin = Math.min(num, curMin * num);

            maxProduct = Math.max(maxProduct, curMax);
        }

        System.out.println(maxProduct);
    }
}
