import java.util.Scanner;

class CounterThread extends Thread {
    private int lower, upper;

    public CounterThread(String name, int lower, int upper) {
        super(name);
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public void run() {
        System.out.println("Thread - " + getName());
        for (int i = lower; i <= upper; i++) {
            System.out.print(i + " ");
            try {
                Thread.sleep(5);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
        System.out.println();
    }
}

class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name of the thread: ");
        String threadName = sc.nextLine();

        System.out.print("Enter the lower range of counter: ");
        int lower = sc.nextInt();

        System.out.print("Enter the upper range of counter: ");
        int upper = sc.nextInt();

        CounterThread counterThread = new CounterThread(threadName, lower, upper);
        counterThread.start();

        sc.close();
    }
}