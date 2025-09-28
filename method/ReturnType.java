package method;

public class ReturnType {

    public static int saad(int a,int b){
        System.out.println("Sum is "+(a+b));
        return a*b;

    }

    public static void main(String[] args) {
        saad(2, 3);

        System.out.println(saad(2, 3));// values should be printed

    }
    
}
