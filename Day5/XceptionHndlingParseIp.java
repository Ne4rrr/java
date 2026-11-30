public class XceptionHndlingParseIp{
    public static void main(String[] args) {
        String input ="12A" ;
        try{
            int no = Integer.parseInt(input);
            System.err.println(no);
        }catch(NumberFormatException e){
            System.out.println("Plz provide digits only.");
        }finally{
            System.out.println("Input processing finished");
        }
    }
}