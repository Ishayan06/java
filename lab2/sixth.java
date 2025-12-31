import java.util.Scanner;
public class sixth{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        int row,column;
        System.out.println("enter the row and column : ");
        row=sc.nextInt();
        column=sc.nextInt();
        int [][] a=new int[row][column];
       
        
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                a [i][j]=sc.nextInt();
            }
        }
        int b=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                if(i==j){
                    b=b+a[i][j];
                    //.out.println(b);
                }
            }

        }
        System.out.println("left ="+b);
        int c=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                if(i+j==row-1){
                    c=c+a[i][j];
                    //.out.println(b);
                }
            }

        }
        System.out.println("right ="+c);
    }
}