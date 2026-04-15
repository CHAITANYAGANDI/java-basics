package constructors;

public class Car {


        String brand;
        int speed;

        Car(){
            brand = "Toyota";
            speed = 100;
        }

        public static void main(String[] args){

            Car c1 = new Car();

            System.out.println("Car Brand: "+c1.brand);
            System.out.println("Car Speed: "+c1.speed);
        }
}

