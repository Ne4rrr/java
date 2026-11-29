public class EmpSaryCalc {
    public static void main(String[] args) {
        Emplyee e1 = new Emplyee(101, 15000, "Amit");
        e1.calcSalary();
        e1.calcSalary( 6000);
    }
    
}

class Emplyee{
    int empId,baseSalry; String empNAme;
    
    Emplyee(){
        System.out.println("Inside default cons");
    }

    Emplyee(int e, int s, String n){
        System.out.println("Inside parameterised cons");
       this.empId=e; this.baseSalry=s; this.empNAme=n;

    }

    void calcSalary(){
          System.out.println("BaseSalry="+baseSalry+ "INR");
    }
    void calcSalary(int bs){
        
        System.out.println("baseSaalry with bonus="+(baseSalry+bs));
    }
}
