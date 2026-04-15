package switchstatements;

import java.util.Scanner;

public class RoleAccess {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your role: ");

        String role = sc.nextLine();

        switch (role.toLowerCase()){

            case "admin":
                System.out.println("Full access");
                break;
            case "manager":
                System.out.println("Moderate access");
                break;
            case "user":
                System.out.println("Limited access");
                break;
            default:
                System.out.println("Unknown role");
        }
    }
}
