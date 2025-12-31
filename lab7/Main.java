import java.util.Scanner;
public class Main 
{
    public String OP1(String str)
    {
        String STR="";
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch>=65 && ch<=90)  
            {
                ch+=32;
                STR+=ch;
            }   
            else if(ch>=97 && ch<=122)  
            {
                ch-=32;
                STR+=ch;
            }       
            else
            {
                STR+=ch;
            }
        }
        return STR;
    }
    public String OP2(String str)
    {
        String STR="";
        for(int i=str.length()-1;i>=0;i--)
        {
            char ch=str.charAt(i);
            STR+=ch;
        }
        return STR;
    }
    public int OP3(String str, String str1)
    {
        int cmp = str.compareTo(str1);
        return cmp;
    }
    public String OP4(String str, String str2, int n)
    {
        String STR="";
        int i=0;
        for(i=0;i<n;i++)
        {
            STR+=str.charAt(i);
        }
        STR+=str2;
        for(int j=i;j<str.length();j++)
        {
            STR+=str.charAt(j);
        }
        return STR;
    }
    public void OP6(String str, char c)
    {
        int flag=0;
        for(int j=0;j<str.length();j++)
        {
            if(str.charAt(j)==c)
            {
                System.out.println("Yes the character is present at index "+j);
                flag=1;
            }
        }
        if(flag==0)
        System.out.println("No it is not present");
    }
    public boolean OP7(String str)
    {
        String STR="";
        for(int i=str.length()-1;i>=0;i--)
        {
            char ch=str.charAt(i);
            STR+=ch;
        }
        if(STR.compareTo(str)==0)
        return true;
        else
        return false;
    }
    public void OP8(String str)
    {
        str=str.toLowerCase();
        int count=0;
        int cv=0;
        int cc=0;
        for(int j=0;j<str.length();j++)
        {
            char ab=str.charAt(j);
            
            if(ab=='a' || ab=='e' || ab=='i' || ab=='o' || ab=='u')
            {
                cv++;
            }
            else if(ab==' ')
            {
                count++;
            }
            else
            {
                cc++;
            }
        }
        System.out.println("Words: "+(count+1));
        System.out.println("Vowels: "+cv);
        System.out.println("Consonants: "+cc);
        
    }
    public static void main(String[] args) 
    {
        Main ob = new Main();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String str=sc.nextLine();
        System.out.println("Enter choice\n(1)Change case of string\n(2)Reverse string\n(3)Compare 2 strings\n(4)insert one string into another string\n(5)Convert string to upper case and lower case\n(6)check position of character in string\n(7)Check wheteher string is palindrome\n(8)Check no of word, vowel and consonant in string");
        int ch = sc.nextInt();
        //String s=sc.next();
        switch(ch)
        {
            case 1:
            String op1= ob.OP1(str);
            System.out.println("String is :"+op1);
            break;
            case 2:
            String op2=ob.OP2(str);
            System.out.println("Reversed String is :"+op2);
            break;
            case 3:
            System.out.println("Enter 2nd string");
            String str1=sc.nextLine();
            int op3=ob.OP3(str, str1);
            System.out.println("Comparison is :"+op3);
            break;
            case 4:
            System.out.println("Enter 2nd string and an index");
            String str2=sc.next();
            int n = sc.nextInt();
            String op4=ob.OP4(str,str2,n);
            System.out.println("String is :"+op4);
            break;
            case 5:
            String Up=str.toUpperCase();
            System.out.println("Upper case string is :"+Up);
            String Down=str.toLowerCase();
            System.out.println("Lower case string is :"+Down);
            break;
            case 6:
            System.out.println("Enter the character:");
            char c = sc.next().charAt(0);
            ob.OP6(str,c);
            break;
            case 7:
            boolean op7=ob.OP7(str);
            if(op7)
            System.out.println("Palindrome");
            else
            System.out.println("Not a Palindrome");
            break;
            case 8:
            ob.OP8(str);           
            break;
            default:
            System.out.println("Wrong choice");
        }

        
    }
}