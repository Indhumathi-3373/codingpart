package TCS_NQT_2025;

public class jump_game {
    public static void main(String[] args) {
        int arr[]={1,2,1,0,5};
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(i>max){
           System.out.println("false");return;
            }
            max=Math.max(max,i+arr[i]);
        }System.out.println("true");
    }
}
