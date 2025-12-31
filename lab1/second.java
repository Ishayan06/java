import java.util.Scanner;

class second{
    public static void main(String[]args) {
        //System.out.print("//write your code here");
        Scanner sc=new Scanner(System.in);
        int grade;
        grade=sc.nextInt();
        if(grade<40){
            System.out.println("F");
        }
        else if(40<=grade && grade<50){
            System.out.println("D");
        }
        else if(50<=grade && grade<60){
            System.out.println("C");
        }
        else if(60<=grade && grade<70){
            System.out.println("B");
        }
        else if(70<=grade && grade<80){
            System.out.println("A");
        }
        else if(80<=grade && grade<90){
            System.out.println("E");
        }
        else{
            System.out.println("O");
        }
    }
}