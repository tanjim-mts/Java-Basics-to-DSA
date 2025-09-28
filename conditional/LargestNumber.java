package conditional;
import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        System.out.print("Enter the Value of a: ");
        Scanner input = new Scanner(System.in);
        int a=input.nextInt();
        System.out.print("Enter the number of : ");
        int b=input.nextInt();
        System.out.print("Enter the number of c: ");
        int c = input.nextInt();


        if(a>b && a>c){
            System.out.println("The largest number is : "+a);
        }
        else if(b>a && b>c){
            System.out.println("The Largeest number is: "+b );

        }

        else{
            System.out.println("The Largest Numgber is : "+c);
        }

    }
    
}
