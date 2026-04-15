package typecasting;


import java.util.Scanner;

public class DivisionCasting {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        double decimalDivisionResult = (double) a/b;
        int c = a/b;

        System.out.println("Integer division: "+c);

        System.out.println("Decimal division:"+decimalDivisionResult);
    }
}
