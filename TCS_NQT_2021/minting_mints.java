import java.util.Scanner;

public class minting_mints {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int len=sc.nextInt();
        int total=n;
        for(int i=0;i<len;i++){
            total=2*total-1;
        }
    System.out.println(total);
    }
}
