public class InhtVehicleMgmt {
    public static void main(String[] args) {
        Vehicle1 b1 = new Bike1("Honda", 200 ,150);
        Vehicle1 c1 = new Car1("Ferrari", 300, 2);
        b1.showDetails();
        c1.showDetails();
    }
    
}

class Vehicle1{
    String brand ; double speed;
    Vehicle1(String brand, double speed){
        this.brand=brand; this.speed=speed;
    }
    void showDetails(){
        System.out.println("Brand:"+brand+"  speed:"+speed);
    }

}

class Bike1 extends Vehicle1{
   int engineCC;
   Bike1(String b,double s, int e){
    super(b,s);  this.engineCC=e;
   }
   @ Override void showDetails(){
    super.showDetails();
    System.out.println("Enginecc="+engineCC);
   }

}

class Car1 extends Vehicle1{
int seats;
 Car1(String b,double s,int seats){
    super(b,s);this.seats=seats;
 } 
 
 @Override 
 void showDetails() {
     
     super.showDetails();
     System.out.println("Seats:"+seats);
 }
}
