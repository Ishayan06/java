import java.util.Scanner;
interface details{
    void earning(int basic);
    void deduction(int basic);
    void bonus(int basic);

}
class Manager implements details{
    public void earning(int basic){
        int earning=basic+((80*basic)/100)+((15*basic)/100);
        System.out.println("Earning : "+earning);
    }
    public void deduction(int basic){
        int reduction=(12*basic)/100;
        System.out.println("Deduction : "+reduction);
    }
    public void bonus(int basic) {
    }
}
class substaff extends Manager{
    public void bonus(int basic){
        int extra=(12*basic)/100;
        super.earning(basic);
        super.deduction(basic);
        System.out.println("Bonus : "+extra);
    }
}
class Third{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the basic amount : ");
        int basic=sc.nextInt();
        substaff staff=new substaff();
        staff.bonus(basic);

    }
}