import java.util.Scanner;
public class third{
    int rollno;
    String name;
    double cgpa;
    public third(int rollno,String name,double  cgpa){
        this.rollno=rollno;
        this.name=name;
        this.cgpa=cgpa;
    }
    void display(){
        System.out.println("the cgpa is "+cgpa+" and student name is "+ name);
    }
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        int num;
        System.out.println("enter the number : ");
        num=sc.nextInt();
        third [] students=new third[num];
        for(int i=0;i<num;i++){
            System.out.println("enter the rollno : ");
            int rollno=sc.nextInt();
            System.out.println("enter the Name : ");
            String name=sc.next();
            System.out.println("enter the cgpa : ");
            double cgpa=sc.nextDouble();
            students[i]=new third(rollno,name,cgpa);
        }
        third highcgpa=students[0];
        for(int i=0;i<num;i++){
            if(highcgpa.cgpa>students[i].cgpa){
                highcgpa=students[i];
            }
        }
        highcgpa.display();


    }
}