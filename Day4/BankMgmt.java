public class BankMgmt {
    public static void main(String[] args) {
        BankAcc b1 = new BankAcc(90,1000,"amit");
               b1.depositMoney(6500);
               b1.withdrawMoney(3000);
               b1.viewBal("Amit", 101);

    }
    
}

class BankAcc{
    int bankAccNo ,priBal; String userName;
    BankAcc(int no, int bal, String name){
        System.out.println("Bank MAnagement Process  ");
        bankAccNo=no; priBal=bal; userName=name;

    }
    void depositMoney(int bal){
      if(bal>0){  priBal+= bal;
        System.out.println("AMount deposited");
        ;}else{
            System.out.println("invalid input");
        }
    }

    void withdrawMoney(int bal){
     if(bal<=0){
        System.out.println("invalid amt");
     }else if(bal<=priBal){ 
            priBal -= bal;
            System.out.println("amount reducted");
     }else{
        System.out.println("Insufficient amount");
     }
    }

    void viewBal(String n,int an ){
        System.out.println("Account Holder= "+userName+ "****** Account no: "+bankAccNo);
        System.out.println("Account BAlance: "+priBal+ "INR");
    }

}
