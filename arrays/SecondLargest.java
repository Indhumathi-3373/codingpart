import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class SecondLargest {
    public static void main(String args[]){
        int[] ArrayValues={23,65,54,62,8};
        int MaxNumber=ArrayValues[0];
        int SecondMax=ArrayValues[0];
        for(int i=0;i<ArrayValues.length;i++){
            if(ArrayValues[i]>MaxNumber){
              int temp=MaxNumber;
            MaxNumber=ArrayValues[i];
            SecondMax=temp;
        }else if(SecondMax<ArrayValues[i] && SecondMax<MaxNumber){
          SecondMax=ArrayValues[i];
        }
    
        // List<Integer> list=Arrays.asList(1,2,3,4,5,1,2,3,4,5);
        // Stream<Integer> listStream=list.stream()
        // .distinct();
        // System.out.println(listStream.toList());
    }System.out.println(SecondMax);
}
}