package ExceptionHandling;

public class ThrowArithmetic14 {
    public static void main(String[] args) {
        try{
            throw new ArithmeticException("Manually Thrown Arithmetic Exception");
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}
