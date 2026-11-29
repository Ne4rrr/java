public class PolymorphPayment {
           public static void main(String[] args) {
            Payment payment;
            payment= new CardPayment();
            payment.pay(1500);
             payment= new UpiPayment();
            payment.pay(100);
           }
    
}

class Payment {
    void pay(double amount){
        System.out.println("Gneric amount : "+amount);
    }
}

class CardPayment extends Payment{
    @Override void pay(double amount){
                System.out.println("Paid by Card : "+amount);

    }
}

class UpiPayment extends Payment{
    @Override void pay(double amount){
                System.out.println("Paid by UPI : "+amount);

    }
}