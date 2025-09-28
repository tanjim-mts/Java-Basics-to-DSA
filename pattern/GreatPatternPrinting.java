package pattern;

public class GreatPatternPrinting {
    public static void main(String[] args) {
        
        pattern2(5);
          pattern3(5);


    }

        static void  pattern1(int n){

        for(int row=1;row<=n; row++){

            for(int col=1;col<=n;col++){
                System.out.print("*");
            };

            //when one row is printed need to add a new line for a new row
            System.out.println();

        }
    }

        static void pattern2(int n){

for(int row=1; row<=n; row++){

            for(int col = 1;col<=row;col++){
                System.out.print("* ");
            };

            //when one row is printed need to add a new line for a new row
            System.out.println();

        }

}

        static void pattern3( int n){
            for( int row=1;row<=n; row++){

                for(int col=1;col<=n-row+1; col++){
                    System.out.print("* ");

                 }

                 System.out.println();
            }


        }


















}