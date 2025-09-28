package conditional;
import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {
    System.out.println("Enter a year");
    Scanner input= new Scanner(System.in) ;
    int year=input.nextInt();
    
     if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)){
        System.out.println("Yes This is Leap Year");
    }
    else{
        System.out.println("No this is not leap");
    }

    }
    
}
