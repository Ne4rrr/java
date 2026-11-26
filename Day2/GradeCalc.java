public class GradeCalc {
    public static void main(String[] args) {
        int marks= 60;
        System.out.println("marks are:  "+marks);
        if(marks>=75){
            System.out.println("it has A grade");
        }else if(marks<75&&marks>=60){
        System.out.println("It has B grade");
        }else if(marks<60 && marks>=45 ){
            System.out.println("it has C grade");
        }else if(marks<45 && marks>=35){
            System.out.println("it has D grade");
        }else {
            System.out.println("Student has failed");
        }
    }
    
}
