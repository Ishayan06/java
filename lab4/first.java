import java.util.Scanner;
 class shape2D{
    double area;
    void calculatecost(){
        System.out.println(area*40);
    }
}
class shape3D extends shape2D{
    double volume;
    void setArea(int length,int width){
        area=length*width;
    }
    void setVolume(int length,int width,int height){
        volume=length*width*height;
    }
    void calculatecost(){
        System.out.println(volume*60);
    }
}
public class first{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the choice : ");
        int choice=sc.nextInt();
        if(choice==1){
            System.out.println("enter the length: ");
            int length=sc.nextInt();
            System.out.println("enter the width: ");
            int width=sc.nextInt();
            shape2D obj =new shape2D();
            obj.area=length*width;
            obj.calculatecost();
        }
        else if(choice==2){
            System.out.println("enter the length: ");
            int length=sc.nextInt();
            System.out.println("enter the width: ");
            int width=sc.nextInt();
            System.out.println("enter the height: ");
            int height=sc.nextInt();
            shape3D obj =new shape3D();
            obj.setArea(length, width);  // Set the 2D base area
            obj.setVolume(length, width, height);
            obj.volume=length*width*height;
            obj.calculatecost();
        }
        
    }
}