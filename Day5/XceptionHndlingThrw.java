public class XceptionHndlingThrw {
    public static void main(String[] args) {
        int age = 15;
        if(age<18){
            throw new IllegalArgumentException("Invalid age ip");
        }
    }
    
}
