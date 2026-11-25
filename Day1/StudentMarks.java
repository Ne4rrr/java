public class StudentMarks {
    public static void main(String[] args) {
        int math = 50;
        int english = 42;
        int marathi = 32;
        int cs= 35;
        int sci = 33;
        int total= math+english+marathi+sci+cs;
        double avg = total/5.0;
        System.out.println("Total : "  +total);
        System.out.println("Average : "  +avg);
    }
    
}
