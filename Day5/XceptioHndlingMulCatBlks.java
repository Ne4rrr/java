public class XceptioHndlingMulCatBlks {
    public static void main(String[] args) {
        System.out.println("TRY  MULTIPLE CATCH:");
        try  {
            int[] values = {10,20};
            System.out.println(values[1]);
            int result =10/0;
            System.out.println(result);

        }catch(ArrayIndexOutOfBoundsException e){
             System.out.println("Invalid aray psoition"+e);
        }
        catch(Exception e){
                    System.out.println("Some other exceptions");

        }//catch(ArithmeticException e){
           // System.out.println("CAnt divide by zero");
        //}
    }
    
}
