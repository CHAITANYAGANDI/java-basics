package operatorsandcalculations;

import java.util.Scanner;

public class CalculatorBasic {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two values to perform mathematical operations");

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum: "+(a+b));
        System.out.println("difference: "+(a-b));
        System.out.println("product: "+(a*b));
        System.out.println("quotient: "+((double) a/b));

    }

}
