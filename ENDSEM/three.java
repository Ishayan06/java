import java.util.*;

class MeanThread extends Thread {
    private int[] numbers;

    MeanThread(int[] numbers) {
        this.numbers = numbers;
    }

    public void run() {
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        double sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double mean = sum / numbers.length;
        System.out.println("Mean: " + mean);
    }
}

class MedianThread extends Thread {
    private int[] numbers;

    MedianThread(int[] numbers) {
        this.numbers = numbers;
    }

    public void run() {
        try {
            Thread.sleep(5000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Arrays.sort(numbers);
        double median;
        int n = numbers.length;
        if (n % 2 == 0) {
            median = (numbers[n / 2 - 1] + numbers[n / 2]) / 2.0;
        } else {
            median = numbers[n / 2];
        }
        System.out.println("Median: " + median);
    }
}

class ModeThread extends Thread {
    private int[] numbers;

    ModeThread(int[] numbers) {
        this.numbers = numbers;
    }

    public void run() {
        try {
            Thread.sleep(10000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int mode = numbers[0];
        int maxCount = 0;

        for (int i = 0; i < numbers.length; i++) {
            int count = 0;
            for (int j = 0; j < numbers.length; j++) {
                if (numbers[j] == numbers[i]) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                mode = numbers[i];
            }
        }

        System.out.println("Mode: " + mode);
    }
}


public class three {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] numbers = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }
        MeanThread meanThread = new MeanThread(numbers);
        MedianThread medianThread = new MedianThread(numbers);
        ModeThread modeThread = new ModeThread(numbers);
        meanThread.start();
        medianThread.start();
        modeThread.start();
        scanner.close();
    }
}
