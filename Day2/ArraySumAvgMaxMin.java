public class ArraySumAvgMaxMin {
    public static void main(String[] args) {
        int[] no={15,19,29,10,28};
        int sum=0;
        for(int i=0;i<no.length;i++){
               sum +=no[i];
        } 
        System.out.println("Sum is: "+sum);

        double avg;
        avg=sum/no.length; 
        System.out.println("Average is: "+avg);

        int min=no[0];
        int max=no[0];

        for(int i=0;i<no.length;i++){
            if(no[i]<min){
                min=no[i];
            }

            if(no[i]>max){
                max=no[i];
            }   
        }
        System.out.println("Max of array is: "+max);
        System.out.println("Min of array is: "+min);
    }
    
}
