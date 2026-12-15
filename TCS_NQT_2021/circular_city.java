import java.util.Scanner;

public class circular_city {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] str = { "TH", "GA", "IC", "HA", "TE", "LU", "NI", "CA" };
        int[] dist = { 800, 600, 750, 900, 1400, 1200, 1100, 1500 };
        String src = sc.nextLine();
        String dst = sc.nextLine();
        int s = -1;
        int d = -1;
        for (int i = 0; i < str.length; i++) {
            if (str[i].equals(src))
                s = i;
            if (str[i].equals(dst))
                d = i;
        }
        if (s == -1 || d == -1 || s == d) {
            System.out.println("invalid input");
            return;
        }
        int distance = 0;
        int i = (s + 1) % 8;

        while (i != d) {
            distance += dist[i];
            i = (i + 1) % 8;
        }

        distance += dist[d];

        double fare = Math.ceil(distance * 5.0 / 1000.0);

        System.out.printf("%.1f INR%n", fare);
    }
}
