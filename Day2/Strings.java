public class Strings {
    public static void main(String[] args) {
        
        String firstName = "Aman";
        String course = new String("Java");

        System.out.println(firstName);
        System.out.println(course);

        //String Functions
        System.out.println(firstName.length());
        System.out.println(firstName.toUpperCase());
        System.out.println(firstName.toLowerCase());
        System.out.println(firstName.charAt(1));
        System.out.println(firstName.substring(2));
        System.out.println(firstName.substring(1, 3));
        System.out.println(firstName.contains("Ama"));
        System.out.println(firstName.equals("java"));
        System.out.println(firstName.equalsIgnoreCase("java"));
        System.out.println(firstName.trim());

        //Comparison & Concatenation
        String a="java";
        String b="java";
        
        System.out.println(a==b);
        System.out.println(a.equals(b));

        int age=2006;
        
        String message = "name: " + firstName + ", Age: "+age;
        System.out.println(message);

        //String Immutability
        String txt= "java";
        txt.toUpperCase();
        System.out.println(txt);

        txt=txt.toUpperCase();
        System.out.println(txt);

    }
    
}
