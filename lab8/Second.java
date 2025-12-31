class Table {
    // Synchronized method to prevent race conditions
    public synchronized void printTable(int number) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + number + " x " + i + " = " + (number * i));
            try {
                Thread.sleep(500); // Simulate processing delay
            } catch (InterruptedException e) {
                System.err.println("Thread interrupted: " + e.getMessage());
            }
        }
    }
}

// Thread class to access the shared resource
class MyThread extends Thread {
    private final Table table;
    private final int number;

    public MyThread(Table table, int number) {
        this.table = table;
        this.number = number;
    }

    @Override
    public void run() {
        table.printTable(number);
    }
}

// Main class to run the threads
public class second {
    public static void main(String[] args) {
        Table table = new Table(); // Shared object

        // Two threads sharing the same resource
        Thread t1 = new MyThread(table, 5);
        Thread t2 = new MyThread(table, 10);

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        t1.start();
        t2.start();
    }
}
