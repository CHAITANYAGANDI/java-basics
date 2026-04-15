package encapsulation;

public class Car {

    private String brand;
    private int speed;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setSpeed(int speed) {

        if(speed<0){
            System.out.println("Invalid speed");
        }
        else{

            this.speed = speed;

        }
    }

    public int getSpeed() {
        return speed;
    }

    public String getBrand() {
        return brand;
    }

    public static void main(String[] args) {

        Car c1 = new Car();
        c1.setBrand("Audi");
        c1.setSpeed(-1);
        System.out.println("Car Brand: "+c1.getBrand());
        System.out.println("Car Speed: "+c1.getSpeed());
    }
}
