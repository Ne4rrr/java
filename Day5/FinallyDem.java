

public class FinallyDem {
    public static void main(String[] args) {
        try{
        int a=20,b=2;
        int r=a/b;
        System.out.println("Div of "+a+" and "+b+" is :"+r);
        
        }catch(ArithmeticException e){
           System.out.println("Cant divide by zero");
        }finally{
           System.out.println("program executes5");
        }
    }
    
}


