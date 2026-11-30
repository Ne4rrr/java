public class XceptionHndlingTryCat {
    public static void main(String[] args) {
       System.out.println("TRY AND CATCH:");
        try  {
            int result = 10/0;
            System.out.println(result);

        }catch(ArithmeticException e){
             System.out.println("Cant divide by zero");
        }
        System.out.println("Programme continues");
        
    }
    
}


