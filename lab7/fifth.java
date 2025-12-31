import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
class fifth{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        
System.out.print("Enter the file name: ");
String filename = sc.nextLine();
int charCount = 0;
int wordCount = 0;
int lineCount = 0;
try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
String line;
while ((line = br.readLine()) != null) {
lineCount++;
charCount += line.length();
wordCount += line.split("\\s+").length;
}
System.out.println("No. of characters - " + charCount);
System.out.println("No. of lines - " + lineCount);
System.out.println("No. of words - " + wordCount);
} catch (IOException e) {
System.out.println("Error: " + e.getMessage());
}
sc.close();

    }
}