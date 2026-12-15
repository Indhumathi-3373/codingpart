package TCS_NQT_2026;

import java.util.Scanner;

public class toggle_all_bits_msb {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Long n=sc.nextLong();
        int bits=Long.toBinaryString(n).length();
        Long mask=(1L<<bits)-1;
        System.out.println(n^mask);
        }
}
