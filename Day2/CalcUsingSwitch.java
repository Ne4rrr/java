public class CalcUsingSwitch {
    public static void main(String[] args) {
        int num=3;
        switch (num) {
            case 1:System.out.println("Addition will perform");
                break;
            case 2:System.out.println("Subtraction will perform");
            break;
            case 3:System.out.println("Multiplication wil perform");
            break;
            case 4:System.out.println("Division will perform");
            break; 
            default:System.out.println("Invalid input");
                break;
        }
    }
    
}
