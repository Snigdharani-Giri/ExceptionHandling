package ExceptionHandling;

public class StackUnwinding13 {
    void m1(){
        m2();
    }

    void m2(){
        m3();
    }

    void m3(){
        int x = 10 /0;
    }

    public static void main(String[] args) {
        StackUnwinding13 obj = new StackUnwinding13();

        try{
            obj.m1();
        }
        catch(ArithmeticException e){
            System.out.println("Exception handled after stack unwinding");
        }
    }
}
