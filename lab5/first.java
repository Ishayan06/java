import java.util.Scanner;
abstract class student{
    int regno;
    int rollno;
    void getinput(int regno,int rollno){
        this.regno=regno;
        this.rollno=rollno;
    }
    abstract void course();
}
class kiitian extends student{
    public void course(){
        System.out.println("Rollno - " + rollno);
        System.out.println("Registration no - " + regno);
        System.out.println("B.Tech. (Computer Science & Engg)");
    }
}
class First{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        kiitian kiitStudent=new kiitian();
        kiitStudent.getinput(2205180,1234567890);
        kiitStudent.course(); 
        
    }
}