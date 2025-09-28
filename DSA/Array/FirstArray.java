package DSA.Array;
import java.util.Scanner;

public class FirstArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 5 size এর array
        int[] arr = new int[5];

        // input
        System.out.println("Enter 5 numbers:");
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        // output
        System.out.println("You entered:");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
