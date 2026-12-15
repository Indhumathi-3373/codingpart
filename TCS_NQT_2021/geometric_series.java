import java.util.Scanner;

public class geometric_series {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long ans = 1;

        if (n % 2 != 0) {
            int exp = (n - 1) / 2;
            for (int i = 0; i < exp; i++) {
                ans *= 2;
            }
        } else {
            int exp = (n / 2) - 1;
            for (int i = 0; i < exp; i++) {
                ans *= 3;
            }
        }

        System.out.println(ans);
        sc.close();
    }
}
