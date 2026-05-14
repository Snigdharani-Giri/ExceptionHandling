package ExceptionHandling;
import java.io.FileReader;
import java.io.IOException;


public class CheckedUnchecked29 {
    //Checked
    public static void main(String[] args) {
        try{
            FileReader fr = new FileReader("abc.txt");
        }
        catch(IOException e){
            System.out.println("Checked Exception Handled");
        }
    }
}


// public class CheckedUnchecked29 {
    //Unchecked
    // public static void main(String[] args) {
    //     try{
    //         int x = 10/0;
    //     }
    //     catch(ArithmeticException e){
    //         System.out.println("Unchecked Exception");
    //     }
    // }
// }


