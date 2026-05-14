package ExceptionHandling;

public class UncheckedException19 {
    public static void main(String[] args) {
        try{
            int x = 100/0;
            System.out.println(x);
        }
        catch(ArithmeticException e){
            System.out.println("Unchecked Exception Handled");
        }
    }
}
