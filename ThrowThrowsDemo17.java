package ExceptionHandling;
import java.io.IOException;;

public class ThrowThrowsDemo17 {
    // public static void main(String[] args) {
    //     throw new ArithmeticException("Using throw keyword");
    // }

    static void display() throws IOException{
        throw new IOException("Using throws keyword");
    }

    public static void main(String[]args){
        try{
            display();
        }
        catch(IOException e){
            System.out.println("Exception handled");
        }
    }

}
