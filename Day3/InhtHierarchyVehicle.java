public class InhtHierarchyVehicle {
    public static void main(String[] args) {
        Car c = new Car();
        c.vehiclemoves();;
        c.carDetails("Ford",199);
        Bike b = new Bike();
        b.vehiclemoves();;
        b.bikeDetails("honda", 150);

        
    }
    
}

class Vehicle{
   String brand; int speed;
   void vehiclemoves(){
    System.out.println("THis is a vehicle and it moves");

   }
   
}

class Bike extends Vehicle{
    void bikeDetails(String brand, int speed){
        System.out.println("Bike's brand :"+brand+ "Bike's Speed: "+speed);

    }

}

class Car extends Vehicle{
void carDetails(String brand, int speed){
    System.out.println("Car Brand: "+brand+ "Car speed: "+speed);
}
}
