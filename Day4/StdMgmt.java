public class StdMgmt {
    public static void main(String[] args) {
        StdMain s1 = new StdMain();
        StdMain s2 = new StdMain();
        s1.stdDetails("rahu;", 13, 34, 45, 23);
        s2.stdDetails("Amit", 34, 45, 34, 26);
        s1.dispaly();;
        s2.dispaly();
    }
    
}

class StdMain{
    int rollNo; String name; 
    double sub1 ,sub2, sub3;

    void stdDetails(String n, int r, double s1, double s2, double s3){
        rollNo=r ; name=n; sub1=s1; sub2=s2; sub3=s3;
       
    }

    double calcTotal(){
       return sub1+sub2+sub3;  
      
    }

    double stdPercentage(){
        return calcTotal()/3;
    }
    void dispaly(){
        System.out.println("Name: "+name+ "     Roll no: "+rollNo);
        System.out.println("Students total:"+calcTotal()+"    Student percentage: "+stdPercentage());
    }
}