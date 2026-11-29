public class InhtHospMgmtSys {
    public static void main(String[] args) {
        Person2 d = new Doctor("Dr.Mathew", 41, "General Surgeon", 800);
        Person2 p = new Patient("bhola Singh", 56, "Diebietic wound", "Dr Mathew");
        System.out.print("DOCTOR= "); d.display1();
        System.err.print("PATIENT= ");p.display1();
    }
    
}

class Person2{
    protected String name; protected int age;
    Person2(String name,int age){
        this.name=name; this.age=age;
    }
    void display1(){
        System.out.println("NAme:"+name+ " Age:"+age);
    }
}

class Doctor extends Person2{
    String specialization; double fee;
    Doctor(String n,int a,String sp,double fee){
         super(n, a);this.specialization=sp;this.fee=fee;
    }
    @Override 
    void display1(){
        super.display1();
        System.out.println("Specialization:"+specialization+" fee:"+fee+"INR");
    }
}

class Patient extends Person2{
    String disease, docAssigned;
    Patient(String n,int a,String dis,String doc){
         super(n, a);this.disease=dis;this.docAssigned=doc;
    }
    @Override 
    void display1(){
        super.display1();
        System.out.println("disease:"+disease+" Doctor Assigned:"+docAssigned);
    }
}