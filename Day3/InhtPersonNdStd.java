public class InhtPersonNdStd {
    public static void main(String[] args) {
        Student3 std11= new Student3();
        std11.displayyy();
    }
    
}

class Person{
    String name="Neha"; int age=23;
    Person(){
        System.out.println("Inside default Constructor");
    }


} 

class Student3 extends Person{
    int rollNo=17; String branch="COMP";

    
 void displayyy(){
        System.out.println("Name:"+name+" Age:"+age+" Roll no :" +rollNo +" branch:"+branch);
    }
} 