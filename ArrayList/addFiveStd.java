package ArrayList;

import java.util.*;;

public class addFiveStd {

 // 1.Create an ArrayList of 5 student names and display them.
public static ArrayList<String> addStudent(){
     ArrayList<String> li=new ArrayList<>();
        li.add("indhu");
        li.add("mathi");
        li.add("gopika");
        li.add("muthu");
        li.add("harini");
        return li;
}

//2. Add 10 numbers to an ArrayList and find the sum
public static int Sum(){
    int sum=0;
    ArrayList<Integer> li=new ArrayList<>();
    li.add(13);
    li.add(78);
    li.add(65);
    li.add(78);
    li.add(33);
    li.add(38);
    li.add(23);li.add(78);
    li.add(13);li.add(78);
    for(int i:li){
        sum+=i;
    }
    return sum;
}
//3

public static int maxNum(){
    int maxNum=0;
     ArrayList<Integer> li=new ArrayList<>();
    li.add(13);
    li.add(78);
    li.add(65);
    li.add(78);
    li.add(33);
    li.add(38);
    li.add(23);li.add(78);
    li.add(13);li.add(78);

    for(int j=0;j<li.size();j++){
        if(li.get(j)>maxNum){
            maxNum=li.get(j);
        }
    }
    return maxNum;
}
//4
public static int minNum(){
    
     ArrayList<Integer> li=new ArrayList<>();
    li.add(13);
    li.add(78);
    li.add(65);
    li.add(78);
    li.add(33);
    li.add(38);
    li.add(23);li.add(78);
    li.add(13);li.add(78);
int minNum=li.get(0);
    for(int j=0;j<li.size();j++){
        if(li.get(j)<minNum){
            minNum=li.get(j);
        }
    }
    return minNum;
}
//5
public static String Student(){
    String name="indhu";
     ArrayList<String> li=new ArrayList<>();
        li.add("indhu");
        li.add("mathi");
        li.add("gopika");
        li.add("muthu");
        li.add("harini");
        for(int i=0;i<li.size();i++){
            if(li.get(i)==name){
                return name;
            }
        }
        return "not found";
}

    // 6. Remove a particular element from an ArrayList
    public static void removeElement() {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Abi", "Ram", "Sam"));
        String elementToRemove = "Sam";
        System.out.println("6. Before: " + list);
        list.remove(elementToRemove);
        System.out.println("   After removing '" + elementToRemove + "': " + list);
    }

    // 7. Create a LinkedList and add elements at the beginning and end
    public static void createLinkedList() {
        LinkedList<String> ll = new LinkedList<>();
        ll.add("Middle");
        ll.addFirst("First");
        ll.addLast("Last");
        ll.addFirst("Very First");
        System.out.println("7. LinkedList after adding at beginning and end: " + ll);
    }

    // 8. Reverse a LinkedList
    public static void reverseLinkedList() {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("A", "B", "C", "D"));
        System.out.println("8. Before reverse: " + list);
        Collections.reverse(list);
        System.out.println("   After reverse: " + list);
    }

    // 9. Remove duplicate numbers using HashSet
    public static void removeDuplicates() {
        int[] nums = {1, 2, 2, 3, 4, 4, 4, 5};
        Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            set.add(n);
        }
        System.out.println("9. Original array: " + Arrays.toString(nums));
        System.out.println("   After removing duplicates using HashSet: " + set);
    }

    // 10. Find common elements between two sets
    public static void findCommonElements() {
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));
        Set<Integer> common = new HashSet<>(set1);
        common.retainAll(set2);
        System.out.println("10. Set1: " + set1);
        System.out.println("    Set2: " + set2);
        System.out.println("    Common elements: " + common);
    }

    public static void main(String[] args) {
       
        // System.out.println(addStudent());
        // System.out.println(Sum());
        // System.out.println(maxNum());
        // System.out.println(minNum());
        //System.out.println(Student());
        //System.out.println(removeElement());
        //System.out.println(removeDuplicates());
        //System.out.println(findCommonElements());
        //System.out.println(createLinkedList());
        //System.out.println(reverseLinkedList());
    }
}
