import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class word_keyword {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String key=sc.nextLine();
       
HashSet<String>set=new HashSet<>(Arrays.asList("break","case","continue", "default", "defer", "else", "for", "func", "goto", "if", "map",
"range", "return", "struct", "type", "var"));
System.out.println(set.contains(key)? key+"is a keyword":key+"is a not keyword");
    }
}
