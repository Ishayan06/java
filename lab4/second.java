import java.util.Scanner;
class Plate{
    int length;
    int width;
    Plate(int length,int width){
        this.length=length;
        this.width=width;
        System.out.println("the length and width of plate is : "+length+" and "+width);
    }
}
class Box extends Plate{
    int height;
    Box(int length,int width,int height){
        super(length,width);
        this.height=height;
        System.out.println("the height of box is : "+height);
    }
}
class WoodBox extends Box{
    int thick;
    WoodBox(int length,int width,int height,int thick){
        super(length,width,height);
        this.thick=thick;
        System.out.println("the thickness of woodbox is : "+thick);
    }
}
public class second{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the length: ");
        int length = sc.nextInt();
        
        System.out.print("Enter the width: ");
        int width = sc.nextInt();
        
        System.out.print("Enter the height: ");
        int height = sc.nextInt();
        
        System.out.print("Enter the thickness: ");
        int thick = sc.nextInt();
        WoodBox obj=new WoodBox(length,width,height,thick);
    }
}