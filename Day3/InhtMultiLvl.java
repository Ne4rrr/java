public class InhtMultiLvl {
    public static void main(String[] args) {
        Dog obj= new Dog();
        obj.breath();
        obj.eat();;
        obj.bark();;
    }

    
}

class LivingThing{
    void breath(){
        System.out.println("Breathing");
    }
}

class Animal extends LivingThing{
    void eat(){
        System.out.println("Eating");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("barking");
    }
}