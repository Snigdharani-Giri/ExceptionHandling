package ExceptionHandling;

public class MultipleCatch6 {
    public static void main(String[] args) {
        try{
            
            int arr[] = new int[5];

            arr[10] = 50;

            int x = 10/0;

        } catch(ArithmeticException e){
            System.out.println("Arithmatic Exception");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Exception");
        }
        catch(Exception e){
            System.out.println("General Exception");
        }
    }
}
