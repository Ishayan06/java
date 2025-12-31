import java.util.Scanner;
public class fourth{
    void subtract(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of a : ");
        int a=sc.nextInt();
        System.out.println("enter the value of b : ");
        int b=sc.nextInt();
        int sub=a-b;
        System.out.println(sub);
    }
    void subtract(int a,float b){
        Scanner sc=new Scanner(System.in);
        float sub=a-b;
        System.out.println(sub);
    }
    
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        fourth oobj=new fourth();
    oobj.subtract();
    oobj.subtract(5,2.4f);

    }
}