import java.util.Scanner;
class Apple{
    void show(){
        System.out.println("its a apple ");
    }
}
class Banana extends Apple{
    void show(){
        System.out.println("its a banana ");
    }
}
class Cherry extends Apple{
    void show(){
        System.out.println("its a cherry ");
    }
}
public class third{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        
        Apple apple = new Apple();
        Banana banana = new Banana(); 
        Cherry cherry = new Cherry();  
        System.out.println("Using Apple reference:");
        apple.show();   
        
        System.out.println("Using Banana reference:");
        banana.show();  
        
        System.out.println("Using Cherry reference:");
        cherry.show(); 
    }
}