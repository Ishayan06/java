import java.util.Scanner;

// Box class
class Box {
    // Data members
    int length, width, height;

    // Constructor to initialize dimensions
    Box(int length, int width, int height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    // Method to calculate and return volume
    int volume() {
        return length * width * height;
    }
}

// Demo class
public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking user input for dimensions
        System.out.println("Enter the dimensions of the box (length, width, height):");
        int length = sc.nextInt();
        int width = sc.nextInt();
        int height = sc.nextInt();

        // Creating an object of the Box class
        Box box = new Box(length, width, height);

        // Calculating and printing the volume
        System.out.println("Volume of the box: " + box.volume());

        // Closing the Scanner
        sc.close();
    }
}