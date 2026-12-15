//package TCS_NQT_2021;

import java.util.Scanner;

public class customer_caesar_cipher {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int key=sc.nextInt();
        if(key<0) {
            System.out.println("Invalid key");
            return;
        }
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            if(c>='A'&&c<='Z') sb.append(((char)((c-'A'+key)%26+'A')));
            else if(c>='a'&&c<='z') sb.append(((char)((c-'a'+key)%26+'a')));
            else if(c>='0'&&c<='9') sb.append(((char)((c-'0'+key)%10+'0')));
            else sb.append(c);
        }System.out.println(sb.toString());
    }
}
