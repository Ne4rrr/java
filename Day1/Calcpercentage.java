public class Calcpercentage {
    public static void main(String[] args) {
        double fullMarksInSingleSub = 50;
        double sub1=27;double sub2=28;double sub3=33;double sub4=26;double sub5=40;double sub6=37;
        System.out.println("% in sub1:" + (sub1/fullMarksInSingleSub)*100 +"%");
        System.out.println("% in sub2:" + (sub2/fullMarksInSingleSub)*100 +"%");
        System.out.println("% in sub3:" + (sub3/fullMarksInSingleSub)*100 +"%");
        System.out.println("% in sub4:" + (sub4/fullMarksInSingleSub)*100 +"%");
        System.out.println("% in sub5:" + (sub5/fullMarksInSingleSub)*100 +"%");
        System.out.println("% in sub6:" + (sub6/fullMarksInSingleSub)*100 +"%");
        System.out.println("Final percentage: " +((sub1+sub2+sub3+sub4+sub5+sub6)/300)*100 +"%");
    }
    
}
