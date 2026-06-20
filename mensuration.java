// area of sphere
// design a mensuration calculator which perform nine operation as option find area,volumn of sphere , cylinder,cube,cuboid

import java.util.Scanner;

public class mensuration {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("1)area of cube 2)volume of cube 3)area of sphere 4)volume of sphere 5)area of cylinder 6)volume of cylinder 7)area of cuboid 8)volume of cuboid");
        int op=s.nextInt();
        switch(op){
            case 1:
                int area=s.nextInt();
                System.out.println("area of cube : "+(6*(area*area)));
                break;
             case 2:
                int volume=s.nextInt();
                System.out.println("volume of cube : "+(volume*volume*volume));
                break;
             case 3:
                int area_sphere=s.nextInt();
                double cal_sphere_area=4*3.14*(area_sphere*area_sphere);
                System.out.println("area of sphere : "+ cal_sphere_area);
                break;
             case 4:
                int radius_sphere=s.nextInt();
                double cal_volume_sphere=(4/3)*3.14*(radius_sphere*radius_sphere);
                System.out.println("volume of sphere : "+cal_volume_sphere);
                break;
            case 5:
                int radius_cylinder=s.nextInt();
                int l=s.nextInt();
                int h=s.nextInt();
                double area_cylinder=2*3.14*radius_cylinder*(l+h);
                System.out.println("area of cylinder "+ area_cylinder);
                break;
            case 6:
                int radius1_cylinder=s.nextInt();
                int height=s.nextInt();
                double volume_cylinder=3.14*(radius1_cylinder*radius1_cylinder)*height;
                System.out.println("volume of cylinder "+volume_cylinder);
                break;
            case 7:
                int side=s.nextInt();
                System.out.println("area of cuboid "+(side*side*side));
                break;
            case 8:
                int sides=s.nextInt();
                System.out.println("volume of the cuboid "+(6*(sides*sides)));
                break;

        }
    }
}