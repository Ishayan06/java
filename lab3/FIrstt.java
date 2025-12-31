import java.util.Scanner;
class Firstt{
    int length, width, height;

    
    Firstt(int length, int width, int height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    void volume() {
        int volume = length * width * height;
        System.out.println(volume);
    }
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length, width, and height:");
        int length = sc.nextInt();
        int width = sc.nextInt();
        int height = sc.nextInt();

        // Creating an object of First
        Firstt obj = new Firstt(length, width, height);

        // Calling the volume method
        obj.volume();
    }
}
// class First {
//     int length, width, height;

//     // Constructor
//     First(int length, int width, int height) {
//         this.length = length;
//         this.width = width;
//         this.height = height;
//     }

//     void volume() {
//         int volume = length * width * height;
//         System.out.println(volume);
//     }
// }

