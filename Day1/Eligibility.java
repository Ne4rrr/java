public class Eligibility{ 
public static void main(String [] args)
  { int age = 19; boolean hasId = true;
     boolean ageEligible = age>= 18;
    boolean eligibility= ageEligible && hasId;
System.out.println("the citizen eligibility is: " +eligibility);
  }
}