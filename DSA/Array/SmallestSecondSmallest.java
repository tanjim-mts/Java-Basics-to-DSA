package DSA.Array;

public class SmallestSecondSmallest {

    public static void main(String[] args) {
        
         int[] a={34,40,12,32,90};

         int min1;
         int min2;

         if(a[0]>a[1]){
            min1=a[1];
            min2=a[0];
         } else{

            min1=a[0];
            min2=a[1];
         }

         for(int i=2;i<a.length;i++){
            if(a[i]<min1){
                min2=min1;
                min1=a[i];
            }
             else if(a[i]<min2){

                min2=a[i];

             }
             



         }



     System.out.println("The lowest number is: " +min1);
      System.out.println("The 2nd lowest number: "+ min2);


    }
    
}
