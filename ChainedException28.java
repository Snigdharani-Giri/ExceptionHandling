package ExceptionHandling;

//Using Constructor
// public class ChainedException28 {
//     public static void main(String[] args) {
//         try{
//             ArithmeticException e = new ArithmeticException("Main Exception");

//             throw new Exception("Chained Exception", e);
//         }
//         catch(Exception ex){
//             System.out.println(ex);
//         }
//     }
// }

// ***********************************************************************
//Using initCause()

public class ChainedException28 {

    public static void main(String[] args) {
        try{
            ArithmeticException e = new ArithmeticException("Original Exception");
            Exception ex = new Exception("New Exception");

            ex.initCause(e);

            throw ex;
        }
        catch(Exception e){
            System.out.println(e);
            System.out.println("Cause: "+e.getCause());
        }
    }
}
