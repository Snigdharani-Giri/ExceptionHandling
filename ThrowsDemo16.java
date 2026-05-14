package ExceptionHandling;

import java.io.IOException;

public class ThrowsDemo16 {
    static void test() throws IOException {
        throw new IOException("Input Output Exception");
    }

    public static void main(String args[]){
        try{
            test();
        }
        catch(IOException e){
            System.out.println("Exception handled");
        }
    }
}
