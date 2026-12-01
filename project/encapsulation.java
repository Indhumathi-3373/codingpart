
class human{
    private int age;
    private String name;

    public int getAge(){
           return age;
    }
    public String getname(){ 
           return name;
    }
    public void setAge(int age){ 
           age=age;
    }
    public void setname(String name){  
           name=name;  //parameter name um object variable name um same ah iruku so jvm local ah iruka parameter value ah ah tha reassign pannum.
    }
}

public class encapsulation {
    public static void main(String[] args) {
        human obj=new human();
         obj.setAge(78);
         obj.setname("indhu");
        System.out.println(obj.getname());
    }
}