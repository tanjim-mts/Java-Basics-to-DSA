package DSA.Array;

//span of an array= max value - min value

public class Span {
    public static void main(String[]args){

        int[] arr={10,2,6,7,3,20,15};
         int max=arr[0];
         int min=arr[0];

         //finding the max value
         for(int i=0; i<arr.length;i++){
                if(arr[i]>max){
                    max=arr[i];
                }

         }

         //FIND the minimum value
         for(int i=0; i<arr.length;i++){
                if(arr[i]<min){
                    min=arr[i];
                }

         }

         System.out.print("max value is: "+max);
         System.out.println();
          System.out.print("min value is: "+min);
          System.out.println();
           System.out.println("Span value max - min= "+(max-min));

          

    }
    

}
