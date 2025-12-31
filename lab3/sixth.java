import java.util.Scanner;

public class sixth {
    
    int length;
    int breadth;

    public sixth() {
        length = 0;
        breadth = 0;
        System.out.println("Default constructor called. Length and Breadth are set to 0.");
    }

    
    public sixth(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
        System.out.println("Parameterized constructor called. Length and Breadth are set according to user input.");
    }

    
    public int calculateArea() {
        return length * breadth;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        sixth rect1 = new sixth();
        System.out.println("Area of rectangle using default constructor: " + rect1.calculateArea());
        System.out.print("Enter length of rectangle: ");
        int length = sc.nextInt();
        System.out.print("Enter breadth of rectangle: ");
        int breadth = sc.nextInt();
        sixth rect2 = new sixth(length, breadth);
        System.out.println("Area of rectangle using parameterized constructor: " + rect2.calculateArea());

        sc.close();
    }
}
