import java.util.Scanner;
public class second{
    static class rectangle{
        int length,width,height;
        // public rectangle(int length,int width,int height) {
        //     this.length=length;
        //     this.width=width;
        //     this.height=height;
        // }
        void read(int length,int width){
            this.length=length;
            this.width=width;
            
        }
        void calculate(){
            int area ,perimeter;
            area=length*width;
            display(area);
        }
        void display(int area){
            System.out.println(area);
        }
    }
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        //int z=sc.nextInt();
        rectangle obj=new rectangle();
        obj.read(x,y);
        obj.calculate();
    }
}