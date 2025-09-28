package conditional;
import java.util.Scanner;

public class PositiveNegativeZeroChecker {
    
public static void main(String[]args){
Scanner sc= new Scanner(System.in);

System.out.print("Enter Your Number to check: ");
int num= sc.nextInt();
int a=0;
  if (num > 0) {
            System.out.println("Positive number");
        } else if (num < 0) {
            System.out.println("Negative number");
        } else {
            System.out.println("Zero");
        }

}

}
