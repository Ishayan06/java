import java.util.Scanner;

public class Pangram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String input = scanner.nextLine().toLowerCase();

        char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        int count = 0;

        for (int i = 0; i < alphabet.length; i++) {
            if (input.indexOf(alphabet[i]) != -1) {
                count++;
            }
        }

        if (count == 26) {
            System.out.println("The string is a pangram.");
        } else {
            System.out.println(" The string is NOT a pangram.");
        }

        scanner.close();
    }
}
