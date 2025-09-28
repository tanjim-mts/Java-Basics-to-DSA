package pattern;

import java.util.Scanner;

public class hudai {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int digits = 0;

        
        int t = temp;
        while (t > 0) {
            t /= 10;
            digits++;
        }

            int divby = 1;
        for (int i = 1; i < digits; i++) {
             divby *= 10;  
            }
        int sum = 0;
      

        while (divby > 0) {
            int digit = temp / divby;     
            sum += digit;

            temp = temp % divby;          
            divby = divby / 10;        
        }

    

        System.out.println(sum);

        sc.close();
    }
    
}
