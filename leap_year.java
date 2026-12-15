
import java.security.KeyStore.Entry;
import java.util.*;
public class leap_year{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        // System.out.println("leap year checking");
        // int year=sc.nextInt();
        // if((year%4==0 || year%400==0) && year%100!=0){
        //     System.out.println("leap year");
        // }else{
        //     System.out.println("Not leap year");

        // }

        //  System.out.println("gcd & hcf");
        //  int num1=sc.nextInt();
        //  int num2=sc.nextInt();
        //  int gcd=1;
        //  while(num2!=0 ){
        //        int temp=num1/num2;
        //        num1=num2;
        //        num2=temp;
        //        System.out.println(num1);
        //  }

        // System.out.println("tables printing");
        // int table=sc.nextInt();
        // for(int i=1;i<=20;i++){
        //     System.out.println(i+" x "+table+" = "+i*table);
        // }

        // System.out.println("fibonacci series");
        // int fib=1;
        // int a=0;
        // for(int i=0;i<8;i++){
        //     int temp=a+fib;
        //     a=fib;
        //     fib=temp;
        //     System.out.println(temp);
        // }

        // System.out.println("floyds pattern");
        // int n=5;
        // int m=0;
        // for(int i=0;i<=n;i++){
           
        //     for(int j=0;j<i+1;j++){  m=m+1; System.out.print(m+" ");}System.out.println();
        // }

       

        // System.out.println("inverted pattern");
        // int n=5;
        // for(int i=1;i<=n;i++){
        //     for(int j=n-i;j>=0;j--){
        //         System.out.print("* ");
        //     }System.out.println();
        //  }

        // System.out.println("reverse string");
        // String s="indhu";
        // for(int i=s.length()-1;i>=0;i--){
        //      System.out.print(s.charAt(i));
        // }

        // System.out.println("palindrome number");
         
        // int org=-121;
        // int x=org;
        // int rev=0;
        // while(x!=0){
        //     int rem=x%10;
        //     rev=rev*10+rem;
        //     x/=10;
        // }
        // if(rev==org) {
        //     System.out.println("true");
        // }else{
        //     System.out.println("false");
        // }
        
        // System.out.println("ArmStrong number");
        // int num=153;
        // int org=num;
        // int res=0;
        // int count=0;
        // int n=num;
        // while(n!=0){
        //     count++;
        //     n/=10;
        // }
        // while(num!=0){
        //     int rem=num%10;
        //     res+=Math.pow(rem, count);
        //     num/=10;
        // }
        // if(org==res){
        //     System.out.println("armstrong");
        // }else{
        //     System.out.println("not");
        // }
   
        
        // System.out.println("Second largest element");

        // int arr[]={1,2,10,4,5};
        // int firstMax=arr[0];
        // int SecondMax=arr[0];
        // for(int i=0;i<arr.length;i++){
        //     if(firstMax<arr[i]){
        //         int temp=firstMax;
        //         firstMax=arr[i];
        //         SecondMax=temp;
        //     }
        //    else if(firstMax>SecondMax && arr[i]>SecondMax) SecondMax=arr[i];
        // }System.out.println(SecondMax);

        // System.out.println("move zeros to end");
        // int arr[]={0,0,1,2,0,3};
        // int count=0;
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]==0) count++;
        //     else if(count>0){
        //         int temp=arr[i];
        //         arr[i]=0;
        //         arr[i-count]=temp;
        //     }
        // }
        // for(int k=0;k<arr.length;k++){
        //     System.out.print(arr[k]);
        // }

        // System.out.println("lcm and hcf");

        // int a=8;
        // int b=4;
        // int hcf=0;
        // for(int i=1;i<=Math.min(a,b);i++){
        //     if(a%i==0 && b%i==0){
        //      hcf=i;
        //     }
        // }
        // int lcm=(a*b)/hcf;
        // System.out.println(lcm+" "+hcf);
        //find contiguous sum of an array
        // subarray must be continues array from subarray

        //System.out.println("maximum sum subarray");
        // int arr[]={1,-2,3,-5,-6};
        // int max=arr[0];
        // int curr=0;
        // for(int i=0;i<arr.length;i++){
        //     curr+=arr[i];
        //     if(curr>max) max=curr;
        //     if(curr<0) curr=0;
        // }
        // System.out.println(max);
         
        //System.out.println("longest palindrome");
        // String s="mom madam a@a wow elephant 1221221";
        //  String p="";
        
        // String arr[]=s.split(" ");
        // int index=-1;
        // int maxLength=0;
        // for(int i=0;i<arr.length;i++){
          
        //    for(int j=arr[i].length()-1;j>=0;j--){
        //     p+=arr[i].charAt(j);
        //    }
        //   if(p.equals(arr[i])){
        //     if(p.length()>maxLength){
        //         maxLength=p.length();
        //         index=i;
        //     }
        //   }
        // p="";
        // }
        // System.out.println(arr[index]);

        //System.out.println("frequency counting ");
        //  int arr[]={1,1,2,3,4,4};
        //  int x=4;
        //   HashMap<Integer, Integer> map = new HashMap<>();

        //  for (int i : arr) {
        //      map.put(i, map.getOrDefault(i, 0) + 1);
        //  }
        //  for(Map.Entry<Integer,Integer> e:map.entrySet()){
        //     System.out.println(e.getKey()+"->"+e.getValue());

        //  }
        // System.out.println(map.getOrDefault(x, 0));

         //lcm and hcf 
//          public class Main {

//     static int gcd(int a, int b) {
//         while (b != 0) {
//             int temp = b;
//             b = a % b;
//             a = temp;
//         }
//         return a;
//     }

//     static int findHCF(int[] arr) {
//         int result = arr[0];

//         for (int i = 1; i < arr.length; i++) {
//             result = gcd(result, arr[i]);
//         }

//         return result;
//     }

//     static int findLCM(int[] arr) {
//         int result = arr[0];

//         for (int i = 1; i < arr.length; i++) {
//             result = (result / gcd(result, arr[i])) * arr[i];
//         }

//         return result;
//     }

//     public static void main(String[] args) {
//         int[] arr = {12, 18, 24};

//         System.out.println("HCF: " + findHCF(arr));
//         System.out.println("LCM: " + findLCM(arr));
//     }
// }

    }
}
