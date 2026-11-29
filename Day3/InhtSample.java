public class InhtSample {
    public static void main(String[] args) {
         Derived obj = new Derived();
         obj.fun1();
         int res = obj.num2;
         System.out.println(res);
    }
    
}
 
class Base{
     int num1=10;
    protected int num2 = 20;
    void display(){
        System.out.println("Inside display");
    }

    void fun(){
        System.out.println("inside fun");
    }
}

class Derived extends Base{
    int num3 = 30;
    int num4 = 40;
    void display1(){
        System.out.println("Inside display1 "+num2);
    }

    void fun1(){
        System.out.println("inside fun1 " );
    }

}
