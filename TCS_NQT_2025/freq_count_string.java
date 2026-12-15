package TCS_NQT_2025;
import java.util.*;
public class freq_count_string {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        HashMap<String,Integer> map=new HashMap<>();
        int n=sc.nextInt();
        String[] str=new String[n];
        for(int i=0;i<str.length;i++){
            str[i]=sc.nextLine();
            map.put(str[i],map.getOrDefault(str[i],0 )+1);
        }
      for(Map.Entry<String,Integer> e:map.entrySet()){
            System.out.println(e.getValue()+" "+e.getKey());
      }
    }
}
