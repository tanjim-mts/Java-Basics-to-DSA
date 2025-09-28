package conditional;
import java.util.Scanner;

public class OddNumber {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Enter a number:");
        int a= input.nextInt();
        
        if (a % 2==0 ){
            System.out.println( a+" The Number is an Even Number");

        }
else{
    System.out.println(a+"The number is an odd number");
}



    }

}
