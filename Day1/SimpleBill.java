public class SimpleBill {
    public static void main(String[] args) {
         double itemPrice = 3000;
         double itemQty = 4;
         double taxRate = 1000;
         double subTotal = itemPrice*itemQty;
         double taxAmnt = itemQty*taxRate;
         double finalBill= subTotal+taxAmnt;
         System.out.println("price:" +itemPrice);
         System.out.println("count:" +itemQty);
         System.out.println("subtotal: "+subTotal);
         System.out.println("tax: "+taxAmnt);
         System.out.println("final bill: "+finalBill);
    }
    
}
