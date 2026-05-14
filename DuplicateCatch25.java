package ExceptionHandling;

public class DuplicateCatch25 {
    public static void main(String[] args) {
        try{
            int x = 10/0;
        }
        catch(ArithmeticException e){
            System.out.println("First Catch Block");
        }
        //Duplicate

        // catch(ArithmeticException e){
        //     System.out.println("Secong Catch block");
        // }
    }
}
