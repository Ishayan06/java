
import java.util.Scanner;
class HrsException extends Exception{
    public HrsException(String message) {
        super(message);
    }

}
class MinException extends Exception{
    public MinException(String message) {
        super(message);
    }

}
class SecException extends Exception{
    public SecException(String message) {
        super(message);
    }

}
class Fourth{
    int hours;
    int min;
    int sec;
    Fourth(int hours,int min,int sec){
        this.hours=hours;
        this.min=min;
        this.sec=sec;
    }
    
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the hour: ");
        int hour=sc.nextInt();
        System.out.println("enter the min : ");
        int min=sc.nextInt();
        System.out.println("enter the sec : ");
        int sec=sc.nextInt();
        try {
            Time t = new Time(hour,min,sec);
            t.setTime(hour, min, sec);
            System.out.println("Correct Time -> " + t.getTime());
        } catch (HrsException | MinException | SecException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}
class Time {
    int hours, minutes, seconds;
    Time(int hour, int min, int sec){
        this.hours=hour;
    this.minutes=min;
    this.seconds=sec;
    }
    public void setTime(int hour, int min, int sec) throws HrsException, MinException, SecException {
        if (hour < 0 || hour > 24) {
            throw new HrsException("Invalid hours");
        }
        if (min < 0 || min > 60) {
            throw new MinException("Invalid minutes");
        }
        if (sec < 0 || sec > 60) {
            throw new SecException("Invalid seconds");
        }
    }
    
    public String getTime() {
        return (hours + ":" + minutes + ":" + seconds);
}
}