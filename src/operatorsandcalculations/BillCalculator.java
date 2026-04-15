package operatorsandcalculations;

import java.util.Scanner;

public class BillCalculator {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Item Price");

        double itemPrice = sc.nextDouble();

        System.out.println("Enter Quantity of each item");
        int quantity = sc.nextInt();

        double totalBill = itemPrice*quantity;


        System.out.println("Total Bill: "+totalBill);



    }
}
