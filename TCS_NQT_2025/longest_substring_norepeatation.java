package TCS_NQT_2025;
import java.util.HashSet;
import java.util.Scanner;

public class longest_substring_norepeatation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s = "abcabcbb";
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        int start=0;
        int end=0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
            int length = right - left + 1;
            if(length>maxLength){
            maxLength=length;
            start=left;
            end=right;
            }
        }

        System.out.println("maxlength"+maxLength);
        System.out.println(s.substring(start,end+1));
    }
}
