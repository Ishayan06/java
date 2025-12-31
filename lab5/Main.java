import java.util.Scanner;

// Hostel class
class Hostel {
    int hostelNo;
    double ACroomCharge;
    double NonACroomCharge;

    // Constructor
    Hostel(int hostelNo, double ACroomCharge, double NonACroomCharge) {
        this.hostelNo = hostelNo;
        this.ACroomCharge = ACroomCharge;
        this.NonACroomCharge = NonACroomCharge;
    }

    void sem_charge() {
        double totalCharge = ACroomCharge + NonACroomCharge;
        System.out.println("Total hostel charge for the semester: " + totalCharge);
    }
}

// Student class (Composition instead of Inheritance)
class Student {
    int rollno;
    String name;
    String branch;
    Hostel hostel;  // Instead of inheritance, we include a Hostel object

    // Student constructor
    Student(int rollno, String name, String branch, Hostel hostel) {
        this.rollno = rollno;
        this.name = name;
        this.branch = branch;
        this.hostel = hostel;  // Assigning the hostel object
    }

    void request() {
        System.out.println("Accommodation requested for: " + name);
        hostel.sem_charge();  // Calling hostel's method correctly
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking Student details
        System.out.print("Enter Roll Number: ");
        int rollno = sc.nextInt();
        sc.nextLine();  // Consume newline
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        // Taking Hostel details
        System.out.print("Enter Hostel Number: ");
        int hostelNo = sc.nextInt();
        System.out.print("Enter AC Room Charge: ");
        double ACroomCharge = sc.nextDouble();
        System.out.print("Enter Non-AC Room Charge: ");
        double NonACroomCharge = sc.nextDouble();

        // Creating Hostel object
        Hostel hostel = new Hostel(hostelNo, ACroomCharge, NonACroomCharge);

        // Creating Student object with Hostel
        Student student = new Student(rollno, name, branch, hostel);

        // Student requesting accommodation
        student.request();

        // Closing Scanner
        sc.close();
    }
}
