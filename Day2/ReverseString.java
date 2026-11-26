public class ReverseString {
    public static void main(String[] args) {
        String x="hello ";
        int strlen = x.length();
        System.out.println("the string is:"+x);
        System.out.print("Reversed string is:");
        for(int i=strlen-1;i>=0;i--){
            System.out.print(x.charAt(i));

        }

        
    }
    
}
