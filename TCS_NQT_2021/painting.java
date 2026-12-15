import java.util.Scanner;

public class painting {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float n=sc.nextFloat();
        float m=sc.nextFloat();
        float intarea=0;float extarea=0;
        for(int i=0;i<n;i++){
            intarea+=sc.nextFloat();
        }for(int i=0;i<m;i++) extarea+=sc.nextFloat();
        double total_cost=intarea*18.0 + extarea*12.0;
        System.out.printf("%.1f INR%n",total_cost);
    }
}
