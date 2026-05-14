package ExceptionHandling;
import java.io.IOException;

class Parent {
    void display() throws IOException {
        System.out.println("Parent Method");
    }
}

class Child extends Parent {
    void display() throws IOException {
        System.out.println("Child Method");
    }
}
public class ThrowsOverriding23 {
    public static void main(String args[]){
        Child obj = new Child();

        try{
            obj.display();
        }
        catch(IOException e){
            System.out.println("Exception Hnadled");
        }
    }
}
