public class Compare {
    public static void main(String[] args) {
        int a= 30; int b=23;
        boolean ee = a==b;
        boolean ne = a!=b;
        boolean greater = a>b;
        boolean less = a<b;
        boolean ge  = a >= b;
        boolean le = a<= b;
        
        System.out.println("a="+a);
        System.out.println("b="+b);
        System.out.println("equal to equal : " +ee);
        System.out.println("not equal:"  +ne);
        System.out.println("greater than: "  +greater);
        System.out.println("less than: "  +less);
        System.out.println("greater or equal :"  +ge);
        System.out.println("less or equal :"  +le);
    }
    
}
