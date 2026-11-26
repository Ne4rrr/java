public class TwoDimArray {
    public static void main(String[] args) {
        
        int[][] arr={{10,20,30,40,50},{60,70,80,90,100}};
        System.out.println("Accessing 70 : " +arr[1][1]);

        System.out.print("[");
        for(int row=0;row<arr.length;row++)
            {
            for(int col=0;col<arr[row].length;col++){
                System.out.print(arr[row][col] +" ");
            }
            System.out.println();
        }
        System.out.print("]");
    }
    
    
}
