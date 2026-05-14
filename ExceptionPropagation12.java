package ExceptionHandling;

public class ExceptionPropagation12 {

    void method1(){
        method2();
    }

    void method2(){
        int x = 10/0;
    }
    public static void main(String[] args) {
        ExceptionPropagation12 obj = new ExceptionPropagation12();

        try{
            obj.method1();
        }
        catch(ArithmeticException e) {
            System.out.println("Exception propagated and handled in main()");
        }
    }
}
