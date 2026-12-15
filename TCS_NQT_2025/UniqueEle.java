package TCS_NQT_2025;
import java.util.*;
public class UniqueEle {
  public static void main(String[] args) {
      int[] arr={1,1,2,3,41,2,3};
      HashMap<Integer,Integer> map=new HashMap<>();
      for(int i:arr){
       map.put(i,map.getOrDefault(i,0)+1);
      }
      for(Map.Entry<Integer,Integer> e:map.entrySet()){
       if(e.getValue()==1){
          System.out.println(e.getKey());
       }
  }
  // using xor
//  int n = sc.nextInt();
// int ans = 0;
// for (int i = 0; i < n; i++) {
// ans ^= sc.nextInt(); //xor will remove same numbers if 3^3=0 ,0^2=2,2^1=3...
// }
// System.out.println(ans);
}
}
