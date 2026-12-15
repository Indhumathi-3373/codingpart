import java.util.Scanner;

public class oxygen_fit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t1,t2,t3;
        int max=0;
        int[] arr=new int[3];
        for(int i=1;i<=3;i++){
           t1=sc.nextInt();
           t2=sc.nextInt();
           t3=sc.nextInt();
           if (t1 < 1 || t1 > 100) t1 = 0;
            if (t2 < 1 || t2 > 100) t2 = 0;
            if (t3 < 1 || t3 > 100) t3 = 0;
            arr[i-1]=(int)Math.round((t1+t2+t3)/3.0); 
            max=Math.max(max,arr[i-1]);  
        }
        if(max<70) System.out.println(" All trainees are unfit");
        else{
            for(int i=0;i<arr.length;i++){
               if(arr[i]==max) System.out.println("Trainee number"+i+1);
             }
    }
}}
