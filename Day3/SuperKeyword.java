public class SuperKeyword {
    public static void main(String[] args) {
        Derived1 obj =  new Derived1(34,35,78,79);
        obj.displayy();
        
    }
    
}

class Base1{
   Base1(){
        System.out.println("Inside Base1 default constructor");
     }

   Base1(int a , int b){
        System.out.println("Inside Base1 Parameterised  constructor");
   }

   void displayy(){
    System.out.println("Inside Base1 display");
   }
}

class Derived1 extends Base1{
   Derived1(){
        System.out.println("Inside Derived1 default constructor");
     }

   Derived1(int a , int b,int x,int y){
         super(a,b);
        System.out.println("Inside  Derived1 Parameterised  constructor");
   }

   void displayy(){
    super.displayy();
    System.out.println("Inside Derived1 display");
   }
}