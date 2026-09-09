class human{
    private int age;
    private String name;

    public int getAge(){
           return age;
    }
    public String getname(){ //getter
           return name;
    }
    public void setAge(int a){ //setter 
           age=a;
    }
    public void setname(String n){  
           name=n;
    }
}
// want getter and setter without typing double tap empty space go to source action then tick the varibles and click ok.

public class encapsulation {
    public static void main(String[] args) {
        human obj=new human();
         obj.setAge(78);
         obj.setname("indhu");
        System.out.println(obj.getname());
    }
}
