import java.util.Scanner;
import java.util.sc;


class InvalidSetException extends Exception {
    public InvalidSetException(String message) {
        super(message);
    }
}

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[8];
        System.out.println("Enter 8 numbers:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }
        
        try {
            analyze(numbers);
        } catch (InvalidSetException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        sc.close();
    }
    
    public static void analyze(int[] numbers) throws InvalidSetException {
        int evenCount = 0;
        int sum = 0;
        

        for (int num : numbers) {
            if (num % 2 == 0) {
                evenCount++;
            }
            sum += num;
        }
        
        int oddCount = numbers.length - evenCount;
        

        if (evenCount != oddCount) {
            throw new InvalidSetException(
                "Unequal count of even and odd numbers! " +
                "Even numbers: " + evenCount + 
                ", Odd numbers: " + oddCount
            );
        }
        
    
        System.out.println("Even and odd counts are equal (4 each)");
        System.out.println("Sum of all numbers: " + sum);
    }
}