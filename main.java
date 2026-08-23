class mobile{
    String brand;
    int price;
    static String name;

    public mobile(){
        brand="";
        price=2342;
        System.out.println("iin constructor");
    }
    static{
        name="volvo";
        System.out.println("in static");
    }
    public void show(){
        System.out.println(brand+" "+name+" "+price);
    }
}


public class main{
    public static void main(String[] args) throws ClassNotFoundException{
        // mobile obj=new mobile();
        // obj.brand="tata";
        // obj.price=234;  
        // mobile.name="smartphone";
        // mobile obj2=new mobile();
        // without creating object we can load class
        Class.forName("mobile");
    }
}