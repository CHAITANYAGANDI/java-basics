package switchstatements;

import java.util.Scanner;

public class SimpleCalculatorSwitch {

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Number");
        int firstNumber = sc.nextInt();
        System.out.println("Enter the Second Number");
        int secondNumber = sc.nextInt();
        System.out.println("Enter the operator to calculate");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("sum: "+(firstNumber+secondNumber));
                break;
            case '-':
                System.out.println("difference: "+(firstNumber-secondNumber));
                break;
            case '*':
                System.out.println("product: "+(firstNumber*secondNumber));
                break;
            case '/':
                System.out.println("division: "+((double) firstNumber/secondNumber));
                break;
            default:
                System.out.println("Invalid operator");
        }
    }
}
