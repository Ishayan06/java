import java.util.Scanner;
public class third{
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int size;
        System.out.println("enter the size : ");
        size=sc.nextInt();
        int [] array =new int[size];
        System.out.println("enter the numbers : ");
        for(int i=0;i<size;i++){
            array[i]=sc.nextInt();
        }
        for(int i=0;i<size-1;i++){
            int flag=0;
            for(int j=0;j<size-1-i;j++){
                if(array[j]>array[j+1]){
                    int temp=array[j+1];
                    array[j+1]=array[j];
                    array[j]=temp;
                    flag++;
                }
        }
        if(flag==0){
            break;
        }
        }
        for(int i=0;i<size;i++){
            System.out.print(array[i]+" ");
        }
    }
}