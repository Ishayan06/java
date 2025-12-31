
import java.util.Scanner;

class lab1{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        int rollno;
        String name,sec ,branch;
        System.out.println("enter the name : ");
        name=sc.nextLine();
        System.out.println("enter the rollno : ");
        rollno=sc.nextInt();
        System.out.println("enter the sec : ");
        sec=sc.next();
        System.out.println("enter the branch : ");
        branch=sc.next();
        System.out.println(name);
        System.out.println(rollno);
        System.out.println(sec);
        System.out.println(branch);


    }
}