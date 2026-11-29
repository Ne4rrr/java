public class InhtMultiLvlEx {
    public static void main(String[] args) {
    Manager m = new Manager();
    m.personView();
    m.empdetail(101,2020);
    m.managerFn(101,980868686);
}   
}

class Person1{
String personName; int mobNo;
void personView (){
    System.out.println("This is person");

}
}

class Employee1 extends Person1 {
protected int empId; int empJoinYr;
void empdetail(int empId, int empJoinYr){
    System.out.println("THe emp id is:"+empId+ " and joining yr is :"+empJoinYr );

}

}

class Manager extends Employee1{
    void managerFn(int empId, int mobNo){
        System.out.println("MAnager emp id is:"+empId+ " and mob no is: "+mobNo );

    }

}
