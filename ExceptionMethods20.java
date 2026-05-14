package ExceptionHandling;

public class ExceptionMethods20 {
    public static void main(String[] args) {
        try{
            int x = 10/0;
        }
        catch(ArithmeticException e){
            System.out.println("Using getMessage(): ");
            System.out.println(e.getMessage());

            System.out.println("\nUsing toString(): ");
            System.out.println(e.toString());

            System.out.println("\nUsing printStackTrace(): ");
            e.printStackTrace();
        }
    }
}
