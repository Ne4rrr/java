public class EmpSaryCalcV2 {
    public static void main(String[] args) {
        Emplyee1 e = new Emplyee1(101, 15000, "Amit");
        e.show1();
        System.out.println(e.calcSalary());
        System.out.println(e.calcSalary(7500));
    }
}

class Emplyee1{
    int empId,baseSalry; String empNAme;
    Emplyee1(){
        this(0,0,"Not assigned");
    }

    Emplyee1(int e, int s, String n){ 
        this.empId=e; this.baseSalry=s; this.empNAme=n;
    }

    int calcSalary(){
               return baseSalry;
                }
    int calcSalary(int bs){
       return baseSalry+bs;        
    }

    void show1(){
        System.out.println(empId+" "+empNAme+"BAsic: "+baseSalry );
    }
}
