//package TCS_NQT_2021;

import java.util.Scanner;

public class sweet_seventeen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next().trim().toUpperCase();
        System.out.println(Long.parseLong(s, 17));
    }
}