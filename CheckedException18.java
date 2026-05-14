package ExceptionHandling;
import java.io.FileReader;
import java.io.IOException;

public class CheckedException18 {
    public static void main(String[] args) {
        try{
            FileReader fr = new FileReader("sample.txt");
            System.out.println("File Opened Successfully");
            fr.close();
        }
        catch(IOException e){
            System.out.println("Checked Exception Handled");
        }

    }
}
