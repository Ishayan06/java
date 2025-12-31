import java.util.Scanner;
class Account {
    int acc_no;
    double balance;
    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        acc_no = sc.nextInt();
        System.out.print("Enter balance: ");
        balance = sc.nextDouble();
    }

    
    void disp() {
        System.out.println("Account Number: " + acc_no);
        System.out.println("Balance: " + balance);
    }
}


class Person extends Account {
    String name;
    String aadhar_no;

    
    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter Aadhar number: ");
        aadhar_no = sc.nextLine();
        super.input(); 
    }

    
    void disp() {
        System.out.println("Name: " + name);
        System.out.println("Aadhar Number: " + aadhar_no);
        super.disp(); 
    }
}

public class Fourth{
    public static void main(String[] args) {
        Person[] persons = new Person[3];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            persons[i] = new Person(); 
            System.out.println("\nEnter details of person " + (i + 1) + ":");
            persons[i].input(); 
        }

        
        System.out.println("\nDetails of 3 persons:");
        for (int i = 0; i < 3; i++) {
            System.out.println("\nDetails of person " + (i + 1) + ":");
            persons[i].disp(); 
        }

        sc.close();
    }
}
