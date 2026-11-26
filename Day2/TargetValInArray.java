public class TargetValInArray {
    public static void main(String[] args) {
        int[] arr={37,57,67,33,29,66};
        int x=69; //Value to search and find its index
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                System.out.println("the num is present in array and its index is "+i );
                break;
            }
        }System.out.println("Num is not in array");
    }
    
}
