import java.util.Scanner;

class CheckArgument extends Exception {
    public CheckArgument(String message) {
        super(message);
    }
}

public class Five {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("enter the size : ");
            int size=scanner.nextInt();
            int[] numbers = new int[4];
            for (int i = 0; i < size; i++) {
                System.out.print("Enter integer " + (i + 1) + ": ");
                if (scanner.hasNextInt()) {
                    numbers[i] = scanner.nextInt();
                } else {
                    throw new CheckArgument("Invalid input, expected an integer.");
                }
            }

            int sum = 0;
            for (int num : numbers) {
                sum += num * num;
            }

            System.out.println("The sum of squares is: " + sum);

        } catch (CheckArgument e) {
            System.out.println("Exception occurred - " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
