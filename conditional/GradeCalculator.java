package conditional;
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[]args) {

    Scanner sc = new Scanner(System.in);

System.out.print("Enter your marks: ");

int marks = sc.nextInt();

  if (marks < 0 || marks > 100) {
            System.out.println("Wrong Input");
        } else if (marks >= 90) {
            System.out.println("Your grade is A+");
        } else if (marks >= 80) {
            System.out.println("Your grade is A");
        } else if (marks >= 70) {
            System.out.println("Your grade is A-");
        } else if (marks >= 60) {
            System.out.println("Your grade is B+");
        } else if (marks >= 50) {
            System.out.println("Your grade is B");
        } else {
            System.out.println("You are fail");
        }
    
}






    }

