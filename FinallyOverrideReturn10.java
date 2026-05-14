package ExceptionHandling;

public class FinallyOverrideReturn10 {

    static int test(){
        try{
            return 10;
        }
        finally {
            return 20;
        }
    }
    public static void main(String[] args) {
        System.out.println("Retured value = "+test());
    }
}
