public class ShapeCalcArea {
    public static void main(String[] args) {
        Shape1 c1 = new Circle1(5);
        System.out.println("Circle area:"+c1.calculateArea1());       
        Shape1 r1 = new Rectangle2(10, 07);
                System.out.println("Rectangle area:"+r1.calculateArea1());       
        Shape1 t1 = new Triangle1(13, 07);
        System.out.println("Triangle area:"+t1.calculateArea1());       
    }
    
}

class Shape1{
    double calculateArea1(){
        return 0;
    }
}

class Circle1 extends Shape1{
    double radius;

     Circle1(double r){
           this.radius=r;
     }
     @Override
    double calculateArea1() {
      return 3.14*radius*radius; 
    }
}
class Rectangle2 extends Shape1{
    double length,breadth;

     Rectangle2(double l,double b){
           this.length=l; this.breadth=b;
     }
     @Override
    double calculateArea1() {
      return length*breadth; 
    }
}
class Triangle1 extends Shape1{
    double base,height;

     Triangle1(double b,double h){
           this.base=b; this.height=h;
     }
     @Override
    double calculateArea1() {
      return 0.5*base*height; 
    }
}