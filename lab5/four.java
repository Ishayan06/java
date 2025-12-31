import java.util.Scanner;

interface Employee {
    void getDetails();
}

interface Manager extends Employee {
    void getDeptDetails();
}

class Head implements Manager {
    public int employeeId;
    public String employeeName;
    public int departmentId;
    public String departmentName;

    public Head(int employeeId, String employeeName, int departmentId, String departmentName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public void getDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
    }

    public void getDeptDetails() {
        System.out.println("Department ID: " + departmentId);
        System.out.println("Department Name: " + departmentName);
    }
}

class four {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Head details:");
        System.out.print("Employee ID: ");
        int headId = sc.nextInt();
        System.out.print("Employee Name: ");
        String headName = sc.next();
        System.out.print("Department ID: ");
        int deptId = sc.nextInt();
        System.out.print("Department Name: ");
        String deptName = sc.next();

        Head head = new Head(headId, headName, deptId, deptName);
        head.getDetails();
        head.getDeptDetails();

        sc.close();
    }
}