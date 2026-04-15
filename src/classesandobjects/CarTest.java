package classesandobjects;

class Car {

    String brand;
    int speed;

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

public class CarTest{

    public static void main(String[] args){

        Car c1 = new Car();
        c1.brand = "Benz";
        c1.speed = 90;
        c1.displayInfo();


    }
}

