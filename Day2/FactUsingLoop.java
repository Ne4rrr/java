public class FactUsingLoop {
    public static void main(String[] args) {
        int n=4;int fact=1;
        for(int i=1;i<=n;i++){
            if (n==0){
                System.out.println(
                    "0! is 1"
                );
            }else{
                fact *= i;
            }
        }System.out.println("the factorial is " +fact);

        
    }
    
}
