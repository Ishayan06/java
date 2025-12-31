import java.util.Scanner;

// Abstract class Figure
abstract class Figure {
    double dimension1, dimension2;

    // Constructor
    Figure(double d1, double d2) {
        this.dimension1 = d1;
        this.dimension2 = d2;
    }

    // Abstract method
    abstract void area();
}

// Triangle class inheriting Figure
class Triangle extends Figure {
    Triangle(double base, double height) {
        super(base, height);
    }

    // Implementation of area() for Triangle
    void area() {
        double result = 0.5 * dimension1 * dimension2;
        System.out.println("Area of Triangle: " + result);
    }
}

// Rectangle class inheriting Figure
class Rectangle extends Figure {
    Rectangle(double length, double breadth) {
        super(length, breadth);
    }

    // Implementation of area() for Rectangle
    void area() {
        double result = dimension1 * dimension2;
        System.out.println("Area of Rectangle: " + result);
    }
}

// Main class to demonstrate Dynamic Method Dispatch
public class DynamicDispatchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input for Triangle
        System.out.print("Enter base and height of Triangle: ");
        double base = sc.nextDouble();
        double height = sc.nextDouble();

        // Taking input for Rectangle
        System.out.print("Enter length and breadth of Rectangle: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();

        // Using Dynamic Method Dispatch
        // Figure fig;

        // // Triangle object
        // fig = new Triangle(base, height);
        // fig.area();  // Calls Triangle's area()

        // // Rectangle object
        // fig = new Rectangle(length, breadth);
        // fig.area();  // Calls Rectangle's area()
        Figure fig1=new Triangle(base, height);
        fig1.area();

        sc.close();
    }
}
