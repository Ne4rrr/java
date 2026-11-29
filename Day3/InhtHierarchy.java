public class InhtHierarchy {
    public static void main(String[] args) {
        Circle obj = new Circle();
        obj.describe();;
        obj.drawCircle();
        Rectanglee obj1 = new Rectanglee();
        obj1.describe();
        obj1.drawRectanglee();;

    }
    
}

class Shape{
    void describe(){
        System.out.println("i am a shape");
    }
}

class Circle extends Shape{
    void drawCircle(){
        System.out.println("Drawing a cicle");
    }
}

class Rectanglee extends Shape{
    void drawRectanglee(){
        System.out.println("Drawing a rectangle");
    }
}