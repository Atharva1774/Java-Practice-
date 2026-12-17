abstract class Pay {
    protected double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void showBalance() {
        System.out.println("This is your balance: " + balance);
    }
}

class CashPayments extends Pay {}
class UpiPayments extends Pay {}

public class Payment {
    public static void main(String[] args) {
        Pay p1 = new CashPayments();
        p1.deposit(100);
        p1.showBalance();
    }
}