import java.util.Scanner;
public class fifth{
    
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        area obj=new area();
        obj.area();
        obj.area(5,3f,7.6f,2);
    }
    static class area{
        void area(){
            Scanner sc=new Scanner(System.in);
            System.out.println("enter radius : ");
            int radius =sc.nextInt();
            System.out.println("enter side : ");
            int side =sc.nextInt();
            System.out.println("enter height : ");
            int height =sc.nextInt();
            System.out.println("enter base : ");
            int base =sc.nextInt();
            double areacircle=3.14*radius*radius;
            System.out.println(areacircle);
            double areatriangle=.5*base*height;
            System.out.println(areatriangle);
            double areasquare=side*side;
            System.out.println(areasquare);
        }
        void area(int radius, float base,float height,int side){
            double areacircle=3.14*radius*radius;
            System.out.println(areacircle);
            double areatriangle=.5*base*height;
            System.out.println(areatriangle);
            double areasquare=side*side;
            System.out.println(areasquare);
        }
    }
}