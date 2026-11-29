public class PaymentPro {
    public static void main(String[] args) {
        Payment1[] payments = {new CreditCardPay(5000),new CashPay(2000),new CreditCardPay(4000),new UPiPay(100)};
        for(Payment1 p :payments){
          p.makePAyment();
        }
       
    }
    
}

abstract class Payment1{
    double amount ;
    Payment1(double amount){
        this.amount=amount;
    }
    abstract void makePAyment();
}

class CreditCardPay extends Payment1{
    CreditCardPay(double a){
        super(a);
    }
    void makePAyment(){
        System.out.println("Card payment:"+amount);
    }
} 

class UPiPay extends Payment1{
    UPiPay(double a){
        super(a);
    }
    void makePAyment(){
        System.out.println("UPI payment:"+amount);
    }
} 

class CashPay extends Payment1{
    CashPay(double a){
        super(a);
    }
    void makePAyment(){
        System.out.println("Cash payment:"+amount);
    }
} 
