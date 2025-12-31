import java.io.*;
import java.util.Scanner;

class second{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "students.txt"; // File to store data
        
        try {
            // Step 1: Writing Student Data to a File
            FileWriter writer = new FileWriter(fileName, true); // Append mode
            
            System.out.print("Enter Student Roll Number: ");
            String rollNo = sc.nextLine();
            
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            
            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();
            
            System.out.print("Enter Marks: ");
            String marks = sc.nextLine();
            
            // Write data to file
            writer.write(rollNo + "," + name + "," + subject + "," + marks + "\n");
            writer.close(); // Close writer
            
            System.out.println("\nStudent details saved successfully!\n");

            // Step 2: Reading Student Data from File
            System.out.println("Reading data from file...");
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                System.out.println("Roll No: " + details[0] +
                                   ", Name: " + details[1] +
                                   ", Subject: " + details[2] +
                                   ", Marks: " + details[3]);
            }
            
            reader.close(); // Close reader
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        sc.close(); // Close scanner
    }
}
