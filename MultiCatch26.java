package ExceptionHandling;

public class MultiCatch26 {
    public static void main(String[] args) {
        
        try {
            int arr[] = new int[3];

            arr[5] = 10;

            int x = 10/0;
        }
        catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
            System.out.println("Exception handled using multi -catch");
        }
    }
}
