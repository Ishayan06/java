import java.util.Scanner;
public class second{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in); 
        int [] array =new int[10];
        System.out.println("enter the numbers : ");
        for(int i=0;i<10;i++){
            array[i]=sc.nextInt();
        }
        int even,odd;
        even=odd=0;
        for (int i = 0; i < 10; i++) {
            if(array[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("even="+even);
        System.out.println("odd="+odd);

        
    }
}