import java.io.*;
import java.util.Scanner;
class four{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        String file1 = "file1.txt";
String file2 = "file2.txt";
try (FileInputStream fis1 = new FileInputStream(file1);
FileInputStream fis2 = new FileInputStream(file2)) {
int byte1, byte2;
int position = 0;
while ((byte1 = fis1.read()) != -1 && (byte2 = fis2.read()) != -1) {
position++;
if (byte1 != byte2) {
System.out.println("Two files are not equal: Byte position at which they differ is " +
position);
return;}
}
if (fis1.read() != -1 || fis2.read() != -1) {
position++;
System.out.println("Two files are not equal: Byte position at which they differ is " +
position);
} else {
System.out.println("Two files are equal.");
}
} catch (IOException e) {
System.out.println("Error: " + e.getMessage());
}

    }
}