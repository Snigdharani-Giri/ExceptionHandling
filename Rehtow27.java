package ExceptionHandling;

public class Rehtow27 {
    public static void main(String[] args) {
        try {
            try{
                int x = 10/0;
            }
            catch(ArithmeticException e){
                System.out.println("Exception caught");
                throw e;
            }
        }
        catch(ArithmeticException e){
            System.out.println("Exception rethrown and handled again");
        }
    }
}
