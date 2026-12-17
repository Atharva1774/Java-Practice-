

public class Balance {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
      try {
        acc.withdraw(5000);
    } catch (InsufficientBalanceException e) {
        System.out.println(e.getMessage());
    }
        
    }
}

class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String msg){
        super(msg);
    }
}


class BankAccount{
    private double balance = 5000;

    public void withdraw(double amount) throws InsufficientBalanceException {
        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero");

        }

        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient Balance available :" + balance);
        }

        balance -= amount;
        System.out.println("Withdraw successful Balance: " + balance);
    }
}
