package TCS_NQT_2025;

public class count_palindrome_number {
    public static void isPalindrome(int num){
        int org=num;
        int rev=0;
        while(num!=0){
         int rem=num%10;
         //rev*=10+rem;//java interpret as rev*(10+rem)
          rev=rev*10+rem;
         num/=10;
        }
        if(org==rev){
            System.out.println(rev);
        }
    
    }
    public static void main(String[] args) {
        int x=10;
        int y=50;
        for(int i=x;i<=y;i++){
            isPalindrome(i);
        }
    }
}
