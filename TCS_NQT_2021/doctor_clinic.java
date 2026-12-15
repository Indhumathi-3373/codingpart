import java.util.Scanner;

public class doctor_clinic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
  
        int total = 0, count = 0;
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) break;
            int age = Integer.parseInt(line);
            count++;
            if (count > 20 || age <= 0 || age > 120) {
                System.out.println("INVALID INPUT");
                return;
            }
            if (age < 17) total += 200;
            else if (age <= 40) total += 400;
            else total += 300;
        }
        System.out.println("Total Income " + total + " INR");
    }
}
