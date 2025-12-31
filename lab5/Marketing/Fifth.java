package Marketing;
import java.util.Scanner; 

public class Fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the employee id and employee name: ");
        int empid = sc.nextInt();
        String ename = sc.next();

        System.out.print("Enter the basic salary: ");
        double basic = sc.nextDouble();

        Sales salesPerson = new Sales(empid, ename, basic);

        System.out.println("The emp id of the employee is " + salesPerson.getEmpid());
        System.out.println("The total earning is " + salesPerson.totalSalary());

        sc.close();
    }
}