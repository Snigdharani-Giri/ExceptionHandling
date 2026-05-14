package ExceptionHandling;
class InvalidAgeException extends Exception {
    InvalidAgeException(String message){
        super(message);
    }
}
public class VotingEligibility21 {
    static void checkAge(int age) throws InvalidAgeException {
        if(age < 18){
            throw new InvalidAgeException("Not eligible for voting");
        }
        else {
            System.out.println("Eligible for voting");
        }
    }

    public static void main(String[] args) {
        
        try{
            checkAge(14);
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
