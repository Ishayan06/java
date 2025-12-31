import java.util.Scanner;
public class fourth{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        //System.out.print("//write your code here");
        int num;
        System.out.println("enter the number to check : ");
        num=sc.nextInt();
        int num1=num;
        int sum=0,r;
        while(num>0){
            r=num%10;
            sum=(sum*10)+r;
            num=num/10;
        }
        if(num1==sum){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not");
        }
    }
}