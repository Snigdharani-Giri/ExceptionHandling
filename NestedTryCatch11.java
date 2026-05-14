package ExceptionHandling;

public class NestedTryCatch11 {
    public static void main(String[] args) {
        try{
            try{
                int x = 10/0;
            }
            catch(ArithmeticException e){
                System.out.println("Inner catch handled ArithmeticException");
            }

            int arr[] = new int[3];

            arr[5] = 100;
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Outer catch handled Array");
        }
    }
}
