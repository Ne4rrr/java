public class XceptionHndlinTryCatFnly {
    public static void main(String[] args) {
        System.out.println("TRY CATCH FINALLY:");
        try{
            System.out.println("opening operation");
            int answer = 10/2;
            System.out.println(answer);
        }catch (ArithmeticException e1){
            System.out.println("Calculation failed");
        }finally{
            System.out.println("Cleanup step");
        }
    }
    
}
