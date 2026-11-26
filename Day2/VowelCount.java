public class VowelCount {
    public static void main(String[] args) {
        String x="historic";
        System.out.println("THe given string:" +x);
        int totalVowel=0;
        for(int i=0;i<x.length();i++){
            char ch= x.toLowerCase().charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                totalVowel++;
            } 
            
        }System.out.println("total no of vowels are:" +totalVowel);
         System.out.println("Number of consonants are: " +(x.length()-totalVowel));
    }
    
}
