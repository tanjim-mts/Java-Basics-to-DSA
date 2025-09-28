package loop;
import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[]args){

        Scanner saad= new Scanner(System.in);
        System.out.print("Enter a number:");
        int num= saad.nextInt();

        for(int i=1;i<=10;i++){

            System.out.println(num+ "*"+i+ "=: " +num*i);

        }


    }
    
}
