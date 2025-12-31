// 1.-Write a program to perform following operations on user entered strings and a character –
// i)Change the case of the string
// ii)Reverse the string
// iii)Compare two strings
// iv)Insert one string into another string
// v)Convert the string to upper case and lower case
// vi)Check whether the character is present in the string and at which position
// vii)Check whether the string is palindrome or not.
// viii)Check the number of word, vowel and consonant in the string

import java.util.Scanner;

class StringOperations {  
    static String changecase(String string1) {  
        return string1.toUpperCase();
    }
    static void count(String string1){
        string1 = string1.trim();
string1 = string1.replace(" ", "");
        char[]arr=string1.toCharArray();
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the first string: ");
        String string1 = sc.nextLine();
        
        System.out.println("Enter the second string: ");
        String string2 = sc.nextLine();
        count(string1);

        // Call the static method directly without creating an instance
        // String result1 = changecase(string1);  

        // // Print the result
        // System.out.println("Uppercase String: " + result1);
        //  System.out.println(new StringBuilder(result1).reverse()); 
        
        sc.close();
    }
}
