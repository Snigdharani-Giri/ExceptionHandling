package ExceptionHandling;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message){
        super(message);
    }
}

class BankAccount {
    double balance = 5000;

    void withdraw(double amount)throws InsufficientBalanceException {
        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        else {
            balance = balance - amount;

            System.out.println("Withdrawl Successful");
            System.out.println("Remaining Balance = "+balance);
        }
    }
}
public class BankAccount22 {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount();

        try {
            ba.withdraw(4000);
        }
        catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}
