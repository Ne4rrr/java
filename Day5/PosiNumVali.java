public class PosiNumVali {
 public static void main(String[] args) {
       double a1 =47, a2=-7;
        try{
            System.out.println("first num:"+a1);
            vlidateNum(a1);
            System.out.println("Second num:"+a2);
            vlidateNum(a2);
            

        } catch(IllegalArgumentException e)
        {   
            System.out.println("invalid num detected");
        }
    }

    public static void vlidateNum(double number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive (greater than 0). Received: " + number);
        }
    }
 }

