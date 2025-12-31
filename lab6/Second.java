public class Second{
    static class indexout extends Exception{
        public indexout (String message){
            super(message);
        }
    }
    public static void main(String[]args) throws indexout {
        int num = 10;
        int den = 8; 
        // try {
        //     int result = num / den ; 
        //     System.out.println("Result of division: " + result); 
        // } catch (ArithmeticException e) {
        //     System.err.println("ArithmeticException caught: " + e.getMessage()); 
        //     System.err.println("cannot divide by zero. please use a non-zero denominator.");
        // } finally {
        //     System.out.println("This is final block.");
        // }
        
        // try{
        if(num/den <2){
            throw new indexout(" error found");
        }
    // }catch(ArithmeticException e){
    //     System.err.println("error");
    // }catch (indexout e) {
    //     System.err.println("Custom Exception caught: " + e.getMessage());
    // }
    }
}