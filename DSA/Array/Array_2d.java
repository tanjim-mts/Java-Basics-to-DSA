package DSA.Array;

import java.util.Scanner;

public class Array_2d {
    
public static void main(String[]args){

        int[][] arr= new int[3][3];// row is mandotory ,column can be empty or filled

        Scanner sc= new Scanner(System.in);

        
        for(int row=0;row<arr.length;row++){

            for(int col=0; col<arr[row].length;col++ ){
                arr[row][col]=sc.nextInt();

            }

        }
            System.out.println("The Matrix is:");
                    for(int row=0;row<arr.length;row++){

                        for(int col=0; col<arr[row].length;col++ ){
                            System.out.print( arr[row][col]+" ");
                            
                                }
                                System.out.println( );  


        }



}

}
