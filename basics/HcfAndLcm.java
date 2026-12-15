package basics;

public class HcfAndLcm {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static int findHCF(int[] arr) {
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {
            result = gcd(result, arr[i]);
        }

        return result;
    }

    static int findLCM(int[] arr) {
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {
            result = (result / gcd(result, arr[i])) * arr[i];// avoid integer overflow
            //result = (result  * arr[i])/( gcd(result, arr[i]));
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {12, 18, 24};

        System.out.println("HCF: " + findHCF(arr));
        System.out.println("LCM: " + findLCM(arr));
    }
}
    
