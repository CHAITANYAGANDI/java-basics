package methods;

public class GreetingUser {

    //    method with no return but with arguments
    public static void greetUser(String name){

        System.out.println("Hello "+name);
    }

    public static void main(String[] args){
        greetUser("Chaitanya");
    }
}
