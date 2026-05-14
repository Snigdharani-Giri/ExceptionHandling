package ExceptionHandling;

public class UnreachableCatch24 {
    public static void main(String[] args) {
         
        try{
            int x = 10/0;
        }

        catch (Exception e){
            System.out.println("General Exception");
        }

        //compile-time error

        // catch(ArithmeticException e){
        //     System.out.println("Arithmetic Exception");
        // }
    }
}
