// import java.util.Scanner;

// public class fourth {
//    public fourth() {
//    }

//    public static void main(String[] var0) {
//       Scanner var1 = new Scanner(System.in);
//       System.out.println("enter the size : ");
//       int var2 = var1.nextInt();
//       int[] var3 = new int[var2];
//       System.out.println("enter the numbers : ");

//       int var4;
//       for(var4 = 0; var4 < var2; ++var4) {
//          var3[var4] = var1.nextInt();
//       }

//       boolean var7 = false;

//       for(int var5 = 0; var5 < var2; ++var5) {
//          var4 = 1;

//          for(int var6 = 1; var6 < var2; ++var6) {
//             if (var3[var5] == var3[var6] && var3[var5] != -1) {
//                var3[var6] = -1;
//                ++var4;
//             }

//             if (var3[var5] == -1) {
//                ++var5;
//             }
//          }

//          System.out.println("occurance of " + var3[var5] + "is : " + var4);
//       }

//    }
// }
class MyClass {
   // Static variable to keep track of the number of objects created
   static int objectCount = 0;
   
   // Constructor
   public MyClass() {
       // Increment the object count whenever a new object is created
       objectCount++;
   }
   
   // Method to get the number of objects created
   public static void displayObjectCount() {
       System.out.println("Number of objects created: " + objectCount);
   }
}

public class fourth {
   public static void main(String[] args) {
       // Create objects of MyClass
       MyClass obj1 = new MyClass();
       MyClass obj2 = new MyClass();
       MyClass obj3 = new MyClass();
       
       // Display the number of objects created
       MyClass.displayObjectCount();  // Output will be 3
   }
}
