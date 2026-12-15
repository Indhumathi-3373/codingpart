package TCS_NQT_2025;

public class weeklyExercise {
    public static void main(String[] args) {
        int[] arr={10,20,34,56,34,23,23};
        int total=0;
        for(int i=0;i<arr.length;i++){
           total+=arr[i];
        }
        System.out.print(total);
        System.out.printf("%.2f%n",total/7.0);
    }
}
