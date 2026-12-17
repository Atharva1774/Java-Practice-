class Payment{
    void Pay(double amount){
        System.out.println("Online Payment"+ amount);
    }
}
class CardPayments extends Payment{
    @Override
    void Pay(double amount){
        System.out.println("Card Payment" + amount);
    } 
}
class UPIPayments extends Payment{
     @Override
    void Pay(double amount){
        System.out.println("UPI Payment" + amount);
    } 
}

public class PaymentPolymorphism {
    public static void main(String[] args) {
   Payment Payment;
   Payment Atharva; 
   Payment Yash;
        Payment = new CardPayments();
        Payment.Pay(1500);
     
        
        Atharva = new CardPayments();
        Atharva.Pay(1500);

        Yash = new UPIPayments();
        Yash.Pay(1550);

        
    }
}
