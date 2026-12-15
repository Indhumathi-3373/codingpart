package TCS_NQT_2026;

import java.util.Scanner;

public class zero_padded_range {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int start=s.nextInt();
        int end=s.nextInt();
        for(int i=start;i<=end;i++){
            int length=Integer.toString(i).length();
            if(length==1){
                System.out.println("0"+i);
            }else{

                System.out.println(i);
            }
        }
    }
}
