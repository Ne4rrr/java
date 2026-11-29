public class OvRideSample {
    public static void main(String[] args) {
       Cat obj = new Cat();
       obj.sound(); 
        
    }
    
}

class Animaal{
    void  sound(){
        System.out.println("Animal makes sound");
    }
}

class Cat extends Animaal{
    @Override void  sound(){
        super.sound();
        System.out.println("Cat meows");
    }
}
