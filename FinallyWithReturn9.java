package ExceptionHandling;

public class FinallyWithReturn9 {

    static int test() {
        try{
            System.out.println("Try block");
            return 10;
        }
        finally{
            System.out.println("Finally Block Executed");
        }
    }
    public static void main(String[] args) {
        int result = test();

        System.out.println("Retured value = "+result);
    }
}
