import java.util.Scanner;
interface Motor{
    int capacity=120;
    void run();
    void consume();
}
class WashingMachine implements Motor{
    public void run(){
        System.out.println("washing machine is running");
    }
    public void consume(){
        System.out.println("washing machine is consuming ");
    }
    void displaycapacity(){
        System.out.println("the capacity is "+capacity);
    }
}
 class second{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        WashingMachine machine=new WashingMachine();
        machine.displaycapacity();
    }
}