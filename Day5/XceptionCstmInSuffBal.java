public class XceptionCstmInSuffBal {
    public static void main(String[] args) {
        double amount1=1666, amount2=4999;
        BankAccont acc1 = new BankAccont();
        try {
            System.out.println("1st withdraw:"+amount1);
            acc1.withdraww(amount1);
            System.out.println("2nd withdrawal:"+amount2);
            acc1.withdraww(amount2);
            
        } catch (InsufficientBalanceException e) {
               System.out.println(e.getMessage());
        }
    }
    
}

class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}

class BankAccont{
    private double balance = 5000;
    public void withdraww(double amount)
        throws InsufficientBalanceException{
            if(amount<=0){
                throw new IllegalArgumentException(
                    "Amount must be grater than zero"
                );
            }
            if (amount>balance){
                throw new InsufficientBalanceException("Insuuficirn balance .Available"+balance);
            }
                balance -=amount; System.err.println("Withdrawal successful balance.available"+balance);
            
        
    }
}
