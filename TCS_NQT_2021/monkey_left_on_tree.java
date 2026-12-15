

import java.util.Scanner;

public class monkey_left_on_tree {
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          int numberOfMonkey=sc.nextInt();
          int m=sc.nextInt();//(banana offered)
          int p=sc.nextInt();//peanut offered
          int k=sc.nextInt();//monkey eating banana
          int j=sc.nextInt();//monkey eating peanut
          if(k<0 || m<0 || p<0||numberOfMonkey<0||j<0) {
              System.out.println("invalid");
              return;
          }
          int down=(k/m)+(j/p)+((k%m!=0||j%p!=0)?1:0);
          System.out.println("monkey left:" + (numberOfMonkey - down));
    }
}
