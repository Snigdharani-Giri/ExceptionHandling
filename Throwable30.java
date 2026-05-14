package ExceptionHandling;

class MyThrowable extends Throwable{
    MyThrowable(String msg){
        super(msg);
    }
}

class MyException extends Exception {
    MyException(String msg){
        super(msg);
    }
}

class MyRuntimeException extends RuntimeException{
    MyRuntimeException(String msg){
        super(msg);
    }
}
public class Throwable30 {
    public static void main(String[] args) {
        try{
            throw new MyException("Custom Checked Exception");
        }
        catch(MyException e){
            System.out.println(e);
        }

        try{
            throw new MyRuntimeException("Custom Runtime Exception");
        }
        catch(MyRuntimeException e){
            System.out.println(e);
        }
    }
}
