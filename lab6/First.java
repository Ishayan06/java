import java.util.Scanner;
class First{
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        try{
            int [] arr={1,2,3,4,5};
            System.out.println(arr[10]);

        }catch(ArrayIndexOutOfBoundsException e){
            System.err.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
            System.err.println("Please check the array index. It's out of bounds.");
        }
    }
}